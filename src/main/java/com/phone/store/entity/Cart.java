package com.phone.store.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "gio_hang")
public class Cart {
    @Id
    @Column(name = "ma_gio_hang", length = 20)
    private String maGioHang;

    @OneToOne
    @JoinColumn(name = "ma_user")
    private User user;
}
