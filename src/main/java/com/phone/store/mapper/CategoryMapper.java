package com.phone.store.mapper;

import com.phone.store.dto.request.CategoryRequestDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    // Chuyển từ Entity sang Response DTO (Dùng khi trả dữ liệu về FE)
    public CategoryResponseDTO toResponseDTO(Category entity) {
        if (entity == null) return null;

        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setMaDanhMuc(entity.getMaDanhMuc());
        dto.setTenDanhMuc(entity.getTenDanhMuc());
        dto.setNgayTao(entity.getNgayTao());

        return dto;
    }

    // Chuyển từ Request DTO sang Entity (Dùng khi nhận dữ liệu để lưu vào DB)
    public Category toEntity(CategoryRequestDTO dto) {
        if (dto == null) return null;

        Category entity = new Category();
        entity.setMaDanhMuc(dto.getMaDanhMuc());
        entity.setTenDanhMuc(dto.getTenDanhMuc());
        // ngayTao sẽ được set ở tầng Service để đảm bảo chính xác thời điểm lưu

        return entity;
    }
}