package com.phone.store.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "chi_tiet_don_hang")
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ma_don_hang")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "ma_bien_the")
    private ProductVariant variant;

    private int soLuong;
    private BigDecimal giaBanLucMua; // Quan trọng: Lưu giá tại thời điểm mua để làm báo cáo
}
