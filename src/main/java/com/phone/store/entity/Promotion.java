package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "khuyen_mai")
@Getter
@Setter
public class Promotion {
    @Id
    @Column(name = "ma_khuyen_mai", length = 20)
    private String maKhuyenMai;

    private String tenKhuyenMai;
    private BigDecimal tienKhuyenMai;
    private LocalDateTime ngayBatDau;
    private LocalDateTime ngayKetThuc;

    @Enumerated(EnumType.STRING)
    private PromotionStatus trangThaiKhuyenMai; // "con" hoặc "het"
    public enum PromotionStatus { con, het }
}


