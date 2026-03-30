package com.phone.store.mapper;

import com.phone.store.dto.request.SupplierRequestDTO;
import com.phone.store.dto.response.SupplierResponseDTO;
import com.phone.store.entity.Supplier;
import org.springframework.stereotype.Component;

@Component
public class SupplierMapper {
    public SupplierResponseDTO toResponseDTO(Supplier entity) {
        if (entity == null) return null;
        SupplierResponseDTO dto = new SupplierResponseDTO();
        dto.setMaNhaCungCap(entity.getMaNhaCungCap());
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
