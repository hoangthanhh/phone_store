package com.phone.store.service;

import com.phone.store.dto.request.BrandRequestDTO;
import com.phone.store.dto.request.CategoryRequestDTO;
import com.phone.store.dto.response.BrandResponseDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.entity.Brand;
import com.phone.store.entity.Category;
import com.phone.store.entity.Product;
import com.phone.store.mapper.BrandMapper;
import com.phone.store.repository.BrandRepository;
import com.phone.store.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;
    private final ProductRepository productRepository;

    public List<BrandResponseDTO> getAllBrands() {
        return brandRepository.findAll().stream()
                .map(brandMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Page<BrandResponseDTO> getBrandsWithPagination(int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayTao");

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Brand> brandPage = brandRepository.findAll(pageable);

        return brandPage.map(brandMapper::toResponseDTO);
    }

    // 2. Lấy chi tiết danh mục theo ID
    public BrandResponseDTO getBrandById(String id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thương hiệu với mã: " + id));
        return brandMapper.toResponseDTO(brand);
    }

    // 3. Thêm mới
    public BrandResponseDTO createBrand(BrandRequestDTO dto) {
        // Kiểm tra trùng mã danh mục trong Database
        if (brandRepository.existsById(dto.getMaThuongHieu())) {
            throw new RuntimeException("Mã thương hiệu '" + dto.getMaThuongHieu() + "' đã tồn tại!");
        }

        Brand brand = brandMapper.toEntity(dto);
        // Thiết lập ngày tạo thủ công
        brand.setNgayTao(LocalDateTime.now());
        return brandMapper.toResponseDTO(brandRepository.save(brand));
    }

    // 4. Cập nhật danh mục
    public BrandResponseDTO updateBrand(String id, BrandRequestDTO dto) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục để cập nhật"));

        // Chỉ cập nhật tên nếu có dữ liệu mới
        if (dto.getTenThuongHieu() != null && !dto.getTenThuongHieu().isBlank()) {
            brand.setTenThuongHieu(dto.getTenThuongHieu());
        }

        return brandMapper.toResponseDTO(brandRepository.save(brand));
    }

    // 5. Xóa danh mục
    @Transactional
    public void deleteBrand(String id) {
        // 1. Kiểm tra tồn tại
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thương hiệu để xóa"));

        // 2. Tìm tất cả sản phẩm đang thuộc thương hiệu này
        List<Product> products = brand.getProducts();

        if (products != null && !products.isEmpty()) {
            // 3. Set Null cho từng sản phẩm để giải phóng khóa ngoại
            for (Product product : products) {
                product.setBrand(null);
            }
            // Lưu thay đổi của các sản phẩm
            productRepository.saveAll(products);
        }

        // 4. Bây giờ mới xóa Thương hiệu một cách an toàn
        brandRepository.delete(brand);
    }
}
