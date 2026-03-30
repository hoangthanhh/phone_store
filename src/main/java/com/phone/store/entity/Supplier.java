package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

// NCC
@Entity
@Table(name = "nha_cung_cap")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supplier {
    @Id
    @Column(name = "ma_nha_cung_cap", length = 20)
    private String maNhaCungCap;

    @Column(name = "ten_nha_cung_cap", nullable = false, length = 255)
    private String tenNhaCungCap;

    @Column(name = "dia_chi", length = 255)
    private String diaChi;

    @Column(name = "dien_thoai", length = 20)
    private String dienThoai;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL)
    private List<Product> products;
}
