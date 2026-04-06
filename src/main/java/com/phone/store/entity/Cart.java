package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "gio_hang")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    @Id
    @Column(name = "ma_gio_hang", length = 20)
    private String maGioHang;

    @OneToOne
    @JoinColumn(name = "ma_user")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai")
    private CartStatus trangThai;

    public enum CartStatus {active, ordered}

    @Column(name = "ngay_tao")
    private LocalDateTime ngayTao;

    // CascadeType.ALL: xoa cart thi xoa cartDetails
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private List<CartDetail> cartDetails;
}
