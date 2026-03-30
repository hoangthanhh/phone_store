package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "bien_the")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariant {
    @Id
    @Column(name = "ma_bien_the", length = 20)
    private String maBienThe;

    @ManyToOne
    @JoinColumn(name = "ma_san_pham") // Khóa ngoại tới Product
    private Product product;

    @Column(name = "ten_bien_the", length = 55)
    private String tenBienThe;

    @Column(name = "img_bien_the", columnDefinition = "TEXT")
    private String hinhAnh;

    private String mauSac;
    private String ram;
    private String dungLuong;

    @Column(name = "gia", precision = 15, scale = 2)
    private BigDecimal gia;

    private int soLuongKho;
}
