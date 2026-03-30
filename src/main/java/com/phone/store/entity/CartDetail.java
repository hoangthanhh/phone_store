package com.phone.store.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "chi_tiet_gio_hang")
public class CartDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ma_gio_hang")
    private Cart cart;

    @ManyToOne
    @JoinColumn(name = "ma_bien_the") // Khách thêm cấu hình cụ thể vào giỏ
    private ProductVariant variant;

    private int soLuong;
}
