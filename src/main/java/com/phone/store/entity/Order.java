package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "don_hang")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @Column(name = "ma_don_hang", length = 20)
    private String maDonHang;

    @ManyToOne
    @JoinColumn(name = "ma_user")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai_don_hang")
    private OrderStatus trangThai; // Cho, Dang giao, Da giao, Da huy

    @ManyToOne
    @JoinColumn(name = "ma_dia_chi")
    private ShippingAddress shippingAddress;

    @ManyToOne
    @JoinColumn(name = "ma_khuyen_mai")
    private Promotion promotion;

    @Column(name = "tong_tien_hang")
    private BigDecimal tongTien;

    @Column(name = "thanh_toan")
    private BigDecimal thanhToan;

    @Column(name = "ngay_tao")
    private LocalDateTime ngayTao;

//    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
//    private List<PayMent> payMents;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetail> orderDetails;

    public enum OrderStatus { cho_duyet, dang_giao, hoan_thanh, da_huy }
}
