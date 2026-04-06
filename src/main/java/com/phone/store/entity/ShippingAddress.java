package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "dia_chi_giao_hang")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingAddress {

    @Id
    @Column(name = "ma_dia_chi", length = 20)
    private String maDiaChi;

    @OneToOne
    @JoinColumn(name = "ma_user",unique = true)
    private User user;

    @Column(name = "ho_ten")
    private String hoTen;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;

    @Column(name = "dia_chi")
    private String diaChi;

    @Column(name = "mac_dinh")
    private Integer macDinh; // 1 là mặc định, 0 là không

    @OneToMany(mappedBy = "shippingAddress", cascade = CascadeType.MERGE)
    private List<Order> orders;
}
