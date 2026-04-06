package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @Column(name = "ma_user", length = 20)
    private String maUser;

    @Column(name = "ten_user", nullable = false, length = 55)
    private String tenUser;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "full_name", length = 255)
    private String fullName;

    @Column(name = "avatar", columnDefinition = "TEXT")
    private String avatar;

    @Column(name = "email", length = 55)
    private String email;

    @Enumerated(EnumType.STRING)
    private UserRole phanQuyen;

    @Column(name = "so_dien_thoai", length = 20)
    private String soDienThoai;

    @Column(name = "ngay_tao", updatable = false)
    private LocalDateTime ngayTao;

    @PrePersist
    protected void onCreate() {
        if (this.ngayTao == null) {
            this.ngayTao = LocalDateTime.now();
        }
    }

    // 1. Một User có 1 địa chỉ giao hàng
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private ShippingAddress address;

    // 2. Một User có một giỏ hàng duy nhất (Quan hệ 1-1 hoặc 1-N tùy logic)
    @OneToOne(mappedBy = "user")
    private Cart cart;

    // 3. Một User có thể có nhiều đơn hàng đã mua
    @OneToMany(mappedBy = "user")
    private List<Order> orders;

    // 4. Một User có thể để lại nhiều đánh giá sản phẩm
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Review> reviews;

    public enum UserRole { admin, khach_hang }
}


