package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "san_pham")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @Column(name = "ma_san_pham", length = 20)
    private String maSanPham;

    @Column(name = "ten_san_pham", nullable = false, length = 255)
    private String tenSanPham;

    @Column(name = "ngay_tao")
    private LocalDateTime ngayTao;

    // --- THIẾT LẬP QUAN HỆ ---

    @ManyToOne
    @JoinColumn(name = "ma_danh_muc", nullable = true) // fk
    private Category category;

    @ManyToOne
    @JoinColumn(name = "ma_thuong_hieu", nullable = true)
    private Brand brand;

    @ManyToOne
    @JoinColumn(name = "ma_nha_cung_cap", nullable = true)
    private Supplier supplier;

    // 1. Một sản phẩm có nhiều biến thể (iPhone 15 có bản 128GB, 256GB...)
    // CascadeType.ALL: Xóa sản phẩm sẽ xóa hết biến thể đi kèm
    @OneToMany(mappedBy = "product", orphanRemoval = true)
    private List<ProductVariant> variants;

    // 2. Một sản phẩm có nhiều lượt đánh giá từ khách hàng
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Review> reviews;
}