package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "don_hang")
@Getter
@Setter
public class Order {
    @Id
    @Column(name = "ma_don_hang", length = 20)
    private String maDonHang;

    @ManyToOne
    @JoinColumn(name = "ma_user")
    private User user;

    private LocalDateTime ngayTao;
    private BigDecimal tongTien;

    @Enumerated(EnumType.STRING)
    private OrderStatus trangThai; // Cho, Dang giao, Da giao, Da huy

    @ManyToOne
    @JoinColumn(name = "ma_dia_chi")
    private ShippingAddress shippingAddress;

    @ManyToOne
    @JoinColumn(name = "ma_khuyen_mai")
    private Promotion promotion;

    private String hinhThucThanhToan; // "COD" hoặc "Chuyển khoản"

    public enum OrderStatus { cho_duyet, dang_giao, hoan_thanh, da_huy }
}
