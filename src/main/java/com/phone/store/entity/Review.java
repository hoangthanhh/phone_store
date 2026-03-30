package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "danh_gia")
@Getter
@Setter
public class Review {
    @Id
    @Column(name = "ma_danh_gia", length = 20)
    private String maDanhGia;

    @ManyToOne
    @JoinColumn(name = "ma_user")
    private User user;

    @ManyToOne
    @JoinColumn(name = "ma_san_pham")
    private Product product;

    private int soSao; // 1-5 sao
    private String noiDung;
    private String phanHoi; // Phản hồi của Admin
    private LocalDateTime ngayDanhGia;
}
