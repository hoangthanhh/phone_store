package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "khuyen_mai")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Promotion {
    @Id
    @Column(name = "ma_khuyen_mai", length = 20)
    private String maKhuyenMai;

    @Column(name = "ten_khuyen_mai")
    private String tenKhuyenMai;

    @Column(name = "tien_khuyen_mai")
    private BigDecimal tienKhuyenMai;

    @Column(name = "ngay_bat_dau")
    private LocalDateTime ngayBatDau;

    @Column(name = "ngay_ket_thuc")
    private LocalDateTime ngayKetThuc;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai_khuyen_mai")
    private PromotionStatus trangThaiKhuyenMai; // "con" hoặc "het"
    public enum PromotionStatus { con, het }

    @OneToMany(mappedBy = "promotion")
    private List<Order> orders;
}


