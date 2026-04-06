package com.phone.store.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "chi_tiet_don_hang")
public class OrderDetail {
    @Id
    @Column(name = "ma_ctdh", length = 20)
    private String maCtdh;
    @ManyToOne
    @JoinColumn(name = "ma_don_hang")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "ma_bien_the")
    private ProductVariant productVariant;

    @Column(name = "so_luong")
    private int soLuong;

    @Column(name = "gia_luc_mua")
    private BigDecimal giaLucMua; // Quan trọng: Lưu giá tại thời điểm mua để làm báo cáo
}
