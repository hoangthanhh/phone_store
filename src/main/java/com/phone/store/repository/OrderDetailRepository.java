package com.phone.store.repository;

import com.phone.store.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, String> {
    // Đổi từ variant -> productVariant
    boolean existsByProductVariant_MaBienThe(String maBienThe);
}
