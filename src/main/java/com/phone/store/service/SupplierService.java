package com.phone.store.service;

import com.phone.store.dto.request.SupplierRequestDTO;
import com.phone.store.dto.response.SupplierResponseDTO;
import com.phone.store.entity.Product;
import com.phone.store.entity.Supplier;
import com.phone.store.mapper.SupplierMapper;
import com.phone.store.repository.ProductRepository;
import com.phone.store.repository.SupplierRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplierService {
    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;
    private final ProductRepository productRepository;

    // 1. Lấy tất cả ncc
    public List<SupplierResponseDTO> getAllSuppliers() {
        return supplierRepository.findAll().stream()
                .map(supplierMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Page<SupplierResponseDTO> getSuppliersWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        // 3. Lấy dữ liệu từ DB
        Page<Supplier> supplierPage = supplierRepository.findAll(pageable);

        // 4. Map sang DTO bằng Mapper thủ công của bạn
        return supplierPage.map(supplierMapper::toResponseDTO);
    }

    // 2. Lấy chi tiết ncc theo ID
    public SupplierResponseDTO getSupplierById(String id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhà cung cấp với mã: " + id));
        return supplierMapper.toResponseDTO(supplier);
    }

    // 3. Thêm mới
    public SupplierResponseDTO createSupplier(SupplierRequestDTO dto) {
        // Kiểm tra trùng
        if (supplierRepository.existsById(dto.getMaNhaCungCap())) {
            throw new RuntimeException("Mã nhà cung cấp '" + dto.getMaNhaCungCap() + "' đã tồn tại!");
        }

        Supplier supplier = supplierMapper.toEntity(dto);

        return supplierMapper.toResponseDTO(supplierRepository.save(supplier));
    }

    // 4. Cập nhật
    public SupplierResponseDTO updateSupplier(String id, SupplierRequestDTO dto) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhà cung cấp để cập nhật"));

        // Chỉ cập nhật tên nếu có dữ liệu mới
        if (dto.getTenNhaCungCap() != null && !dto.getTenNhaCungCap().isBlank()) {
            supplier.setTenNhaCungCap(dto.getTenNhaCungCap());
        }
        if (dto.getDienThoai() != null && !dto.getDienThoai().isBlank()) {
            supplier.setDienThoai(dto.getDienThoai());
        }
        if (dto.getDiaChi() != null && !dto.getDiaChi().isBlank()) {
            supplier.setDiaChi(dto.getDiaChi());
        }

        return supplierMapper.toResponseDTO(supplierRepository.save(supplier));
    }

    // 5. Xóa
    @Transactional
    public void deleteSupplier(String id) {
        // 1. Kiểm tra tồn tại
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhà cung cấp để xóa"));

        // 2. Tìm tất cả sản phẩm đang thuộc thương hiệu này
        List<Product> products = supplier.getProducts();

        if (products != null && !products.isEmpty()) {
            for (Product product : products) {
                product.setSupplier(null);
            }
            productRepository.saveAll(products);
        }

        supplierRepository.delete(supplier);
    }
}
