package com.phone.store.mapper;

import com.phone.store.dto.request.ProductRequestDTO;
import com.phone.store.dto.response.ProductResponseDTO;
import com.phone.store.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductResponseDTO toResponseDTO(Product entity) {
        if (entity == null) return null;

        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setMaSanPham(entity.getMaSanPham());
        dto.setTenSanPham(entity.getTenSanPham());
        dto.setNgayTao(entity.getNgayTao());

        // Kiểm tra Null an toàn trước khi lấy tên
        dto.setTenDanhMuc(entity.getCategory() != null
                ? entity.getCategory().getTenDanhMuc()
                : "Chưa phân loại danh mục"); // Hiển thị mặc định nếu danh mục đã bị xóa

        dto.setTenThuongHieu(entity.getBrand() != null
                ? entity.getBrand().getTenThuongHieu()
                : "Không có thương hiệu");

        dto.setTenNhaCungCap(entity.getSupplier() != null
                ? entity.getSupplier().getTenNhaCungCap()
                : "Chưa có nhà cung cấp");

        return dto;
    }

    public Product toEntity(ProductRequestDTO dto) {
        if (dto == null) return null;

        Product entity = new Product();
        entity.setMaSanPham(dto.getMaSanPham());
        entity.setTenSanPham(dto.getTenSanPham());
        // Lưu ý: Category/Brand/Supplier sẽ được set trong Service sau khi tìm thấy từ DB
        return entity;
    }
}
