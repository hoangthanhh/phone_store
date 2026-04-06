package com.phone.store.mapper;

import com.phone.store.dto.response.PromotionResponseDTO;
import com.phone.store.entity.Promotion;
import org.springframework.stereotype.Component;

@Component
public class PromotionMapper {
    public PromotionResponseDTO toResponseDTO(Promotion entity) {
        if (entity == null) return null;
        PromotionResponseDTO dto = new PromotionResponseDTO();
        dto.setMa(entity.getMaNhaCungCap());
        dto.setTenNhaCungCap(entity.getTenNhaCungCap());
        dto.setDiaChi(entity.getDiaChi());
        dto.setDienThoai(entity.getDienThoai());
        return dto;
    }

    public Supplier toEntity(SupplierRequestDTO dto) {
        if (dto == null) return null;
        Supplier entity = new Supplier();
        entity.setMaNhaCungCap(dto.getMaNhaCungCap());
        entity.setTenNhaCungCap(dto.getTenNhaCungCap());
        entity.setDiaChi(dto.getDiaChi());
        entity.setDienThoai(dto.getDienThoai());
        return entity;
    }
}
