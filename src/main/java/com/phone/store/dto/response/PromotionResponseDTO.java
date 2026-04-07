package com.phone.store.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PromotionResponseDTO {
    private String maKhuyenMai;
    private String tenKhuyenMai;
    private BigDecimal tienKhuyenMai;
    private LocalDateTime ngayBatDau;
    private LocalDateTime ngayKetThuc;
    private String trangThai; // "con" hoặc "het"
}