package com.phone.store.service;

import com.phone.store.dto.request.ProductRequestDTO;
import com.phone.store.dto.response.ProductResponseDTO;
import com.phone.store.entity.Brand;
import com.phone.store.entity.Category;
import com.phone.store.entity.Product;
import com.phone.store.entity.Supplier;
import com.phone.store.mapper.ProductMapper;
import com.phone.store.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final SupplierRepository supplierRepository;
    private final ProductVariantRepository productVariantRepository;
    private final ReviewRepository reviewRepository;
    private final ProductMapper productMapper;

    // 1. Lấy danh sách có phân trang (Sắp xếp mới nhất lên đầu)
    public Page<ProductResponseDTO> getProductsWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "ngayTao"));
        return productRepository.findAll(pageable).map(productMapper::toResponseDTO);
    }

    // 2. Tìm theo ID
    public ProductResponseDTO getProductById(String id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm mã: " + id));
        return productMapper.toResponseDTO(product);
    }

    // 3. Thêm mới Sản phẩm (Thêm tất cả các trường)
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        // Kiểm tra trùng mã
        if (productRepository.existsById(dto.getMaSanPham())) {
            throw new RuntimeException("Mã sản phẩm '" + dto.getMaSanPham() + "' đã tồn tại!");
        }

        Product product = productMapper.toEntity(dto);
        product.setNgayTao(LocalDateTime.now());

        // Gán đầy đủ Danh mục, Thương hiệu, Nhà cung cấp vào Sản phẩm
        assignRelations(product, dto);

        Product savedProduct = productRepository.save(product);
        return productMapper.toResponseDTO(savedProduct);
    }

    // 4. Cập nhật Sản phẩm (Cập nhật mọi trường trừ maSanPham và ngayTao)
    @Transactional
    public ProductResponseDTO updateProduct(String id, ProductRequestDTO dto) {
        // Chặn lỗi: ID trên URL khác với ID trong JSON gửi lên
        if (dto.getMaSanPham() != null && !id.equals(dto.getMaSanPham())) {
            throw new RuntimeException("Mã sản phẩm trên đường dẫn và trong dữ liệu không khớp nhau!");
        }

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm để cập nhật"));

        // Cập nhật tên sản phẩm
        existingProduct.setTenSanPham(dto.getTenSanPham());

        // Cập nhật lại 3 khóa ngoại (Nếu Admin đổi Danh mục/Thương hiệu/Nhà cung cấp)
        assignRelations(existingProduct, dto);

        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toResponseDTO(updatedProduct);
    }

    // --- Hàm Helper dùng chung để gán 3 khóa ngoại ---
    private void assignRelations(Product product, ProductRequestDTO dto) {
        if (dto.getMaDanhMuc() != null && !dto.getMaDanhMuc().isBlank()) {
            Category category = categoryRepository.findById(dto.getMaDanhMuc())
                    .orElseThrow(() -> new RuntimeException("Danh mục không tồn tại"));
            product.setCategory(category);
        } else {
            product.setCategory(null);
        }

        if (dto.getMaThuongHieu() != null && !dto.getMaThuongHieu().isBlank()) {
            Brand brand = brandRepository.findById(dto.getMaThuongHieu())
                    .orElseThrow(() -> new RuntimeException("Thương hiệu không tồn tại"));
            product.setBrand(brand);
        } else {
            product.setBrand(null);
        }

        if (dto.getMaNhaCungCap() != null && !dto.getMaNhaCungCap().isBlank()) {
            Supplier supplier = supplierRepository.findById(dto.getMaNhaCungCap())
                    .orElseThrow(() -> new RuntimeException("Nhà cung cấp không tồn tại"));
            product.setSupplier(supplier);
        } else {
            product.setSupplier(null);
        }
    }

    // 5. Lọc sản phẩm theo Danh mục
    public Page<ProductResponseDTO> getProductsByCategory(String maDanhMuc, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "ngayTao"));
        return productRepository.findByCategory_MaDanhMuc(maDanhMuc, pageable)
                .map(productMapper::toResponseDTO);
    }

    // 6. Lọc sản phẩm theo Thương hiệu
    public Page<ProductResponseDTO> getProductsByBrand(String maThuongHieu, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "ngayTao"));
        return productRepository.findByBrand_MaThuongHieu(maThuongHieu, pageable)
                .map(productMapper::toResponseDTO);
    }

    // 7. Xóa sản phẩm (An toàn tuyệt đối)
    @Transactional
    public void deleteProduct(String id) {
        // 1. Kiểm tra xem sản phẩm có đang chứa biến thể nào không
        if (productVariantRepository.existsByProduct_MaSanPham(id)) {
            throw new RuntimeException("Không thể xóa! Vui lòng xóa hết các biến thể của sản phẩm này trước.");
        }

        // 2. Kiểm tra xem có ai đánh giá sản phẩm này chưa
        if (reviewRepository.existsByProduct_MaSanPham(id)) {
            throw new RuntimeException("Không thể xóa! Sản phẩm này đã có lượt đánh giá từ khách hàng.");
        }

        productRepository.deleteById(id);
    }
}