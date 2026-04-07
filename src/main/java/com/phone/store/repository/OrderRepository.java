package com.phone.store.repository;

import com.phone.store.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {
    boolean existsByPromotion_MaKhuyenMai(String maKhuyenMai);
    boolean existsByUser_MaUser(String maUser);
}
