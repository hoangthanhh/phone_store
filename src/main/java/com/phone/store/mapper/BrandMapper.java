package com.phone.store.mapper;

import com.phone.store.dto.request.BrandRequestDTO;
import com.phone.store.dto.response.BrandResponseDTO;
import com.phone.store.entity.Brand;
import org.springframework.stereotype.Component;

@Component
public class BrandMapper {
    public BrandResponseDTO toResponseDTO(Brand entity) {
        if (entity == null) return null;

        BrandResponseDTO dto = new BrandResponseDTO();
        dto.setMaThuongHieu(entity.getMaThuongHieu());
        dto.setTenThuongHieu(entity.getTenThuongHieu());
        dto.setNgayTao(entity.getNgayTao());

        return dto;
    }

    // Chuyển từ Request DTO sang Entity (Dùng khi nhận dữ liệu để lưu vào DB)
    public Brand toEntity(BrandRequestDTO dto) {
        if (dto == null) return null;

        Brand entity = new Brand();
        entity.setMaThuongHieu(dto.getMaThuongHieu());
        entity.setTenThuongHieu(dto.getTenThuongHieu());
        // ngayTao sẽ được set ở tầng Service để đảm bảo chính xác thời điểm lưu

        return entity;
    }
}
