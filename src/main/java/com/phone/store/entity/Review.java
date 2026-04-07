package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "danh_gia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    @Column(name = "so_sao")
    private int soSao; // 1-5 sao

    @Column(name = "noi_dung")
    private String noiDung;

    @Column(name = "phan_hoi")
    private String phanHoi; // Phản hồi của Admin

    @Column(name = "ngay_danh_gia")
    private LocalDateTime ngayDanhGia;

    @Column(name = "trang_thai")
    private Boolean trangThai = true; // true = Đang hiển thị, false = Đã bị Admin ẩn
}
