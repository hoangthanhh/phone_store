package com.phone.store.dto.response;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductVariantResponseDTO {
    private String maBienThe;
    private String maSanPham;
    private String tenSanPham;
    private String tenBienThe;
    private String hinhAnh;
    private String mauSac;
    private String ram;
    private String dungLuong;
    private BigDecimal gia;
    private int soLuongKho;
}