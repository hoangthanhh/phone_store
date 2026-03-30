package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity // THIẾU CÁI NÀY NÊN BỊ LỖI
@Table(name = "dia_chi_giao_hang")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingAddress {

    @Id
    @Column(name = "ma_dia_chi", length = 20)
    private String maDiaChi;

    @ManyToOne
    @JoinColumn(name = "ma_user")
    private User user;

    private String hoTen;
    private String soDienThoai;
    private String diaChi;

    @Column(name = "mac_dinh")
    private Integer macDinh; // 1 là mặc định, 0 là không
}
