package com.phone.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chi_tiet_gio_hang")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartDetail {

    @Id
    @Column(name = "ma_ctgh", length = 20)
    private String maCtgh;

    @ManyToOne
    @JoinColumn(name = "ma_gio_hang")
    private Cart cart;

    @ManyToOne
    @JoinColumn(name = "ma_bien_the")
    private ProductVariant productVariant;

    @Column(name = "so_luong")
    private int soLuong;
}
