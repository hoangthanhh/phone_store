package com.phone.store.mapper;

import com.phone.store.dto.request.ProductVariantRequestDTO;
import com.phone.store.dto.response.ProductVariantResponseDTO;
import com.phone.store.entity.ProductVariant;
import org.springframework.stereotype.Component;

@Component
public class ProductVariantMapper {
    public ProductVariantResponseDTO toResponseDTO(ProductVariant entity) {
        if (entity == null) return null;

        ProductVariantResponseDTO dto = new ProductVariantResponseDTO();
        dto.setMaBienThe(entity.getMaBienThe());
        dto.setTenBienThe(entity.getTenBienThe());
        dto.setHinhAnh(entity.getHinhAnh());
        dto.setMauSac(entity.getMauSac());
        dto.setDungLuong(entity.getDungLuong());
        dto.setRam(entity.getRam());
        dto.setSoLuongKho(entity.getSoLuongKho());

        if (entity.getProduct() != null) {
            dto.setMaSanPham(entity.getProduct().getMaSanPham());
            dto.setTenSanPham(entity.getProduct().getTenSanPham());
        }
        return dto;
    }

    public ProductVariant toEntity(ProductVariantRequestDTO dto) {
        if (dto == null) return null;
        ProductVariant entity = new ProductVariant();
        entity.setMaBienThe(dto.getMaBienThe());
        entity.setTenBienThe(dto.getTenBienThe());
        entity.setHinhAnh(dto.getHinhAnh());
        entity.setMauSac(dto.getMauSac());
        entity.setRam(dto.getRam());
        entity.setDungLuong(dto.getDungLuong());
        entity.setGia(dto.getGia());
        entity.setSoLuongKho(dto.getSoLuongKho());

        return entity;
    }
}
