package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "danh_muc")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @Column(name = "ma_danh_muc", length = 20)
    private String maDanhMuc;

    @Column(name = "ten_danh_muc", nullable = false, length = 255)
    private String tenDanhMuc;

    @Column(name = "ngay_tao")
    private LocalDateTime ngayTao;

    // QUAN HỆ: Một danh mục có nhiều sản phẩm
    // mappedBy trỏ tới tên biến "category" trong class Product sau này
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;
}