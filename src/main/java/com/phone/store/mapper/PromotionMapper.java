package com.phone.store.mapper;

import com.phone.store.dto.request.PromotionRequestDTO;
import com.phone.store.dto.response.PromotionResponseDTO;
import com.phone.store.entity.Promotion;
import org.springframework.stereotype.Component;

@Component
public class PromotionMapper {

    // Chuyển từ Entity -> Response DTO
    public PromotionResponseDTO toResponseDTO(Promotion entity) {
        if (entity == null) return null;

        PromotionResponseDTO dto = new PromotionResponseDTO();
        dto.setMaKhuyenMai(entity.getMaKhuyenMai());
        dto.setTenKhuyenMai(entity.getTenKhuyenMai());
        dto.setTienKhuyenMai(entity.getTienKhuyenMai());
        dto.setNgayBatDau(entity.getNgayBatDau());
        dto.setNgayKetThuc(entity.getNgayKetThuc());
        // Trả về chuỗi trạng thái ("con" hoặc "het")
        if (entity.getTrangThaiKhuyenMai() != null) {
            dto.setTrangThai(entity.getTrangThaiKhuyenMai().name());
        }
        return dto;
    }

    // Chuyển từ Request DTO -> Entity (Dùng khi Thêm mới)
    public Promotion toEntity(PromotionRequestDTO dto) {
        if (dto == null) return null;

        Promotion entity = new Promotion();
        entity.setMaKhuyenMai(dto.getMaKhuyenMai());
        entity.setTenKhuyenMai(dto.getTenKhuyenMai());
        entity.setTienKhuyenMai(dto.getTienKhuyenMai());
        entity.setNgayBatDau(dto.getNgayBatDau());
        entity.setNgayKetThuc(dto.getNgayKetThuc());

        // Mặc định khi mới tạo thì trạng thái luôn là "con" (còn hạn)
        entity.setTrangThaiKhuyenMai(Promotion.PromotionStatus.con);
        return entity;
    }
}