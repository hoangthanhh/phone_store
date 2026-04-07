package com.phone.store.repository;

import com.phone.store.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariant, String> {
    List<ProductVariant> findByProduct_MaSanPham(String maSanPham);

    boolean existsByProduct_MaSanPham(String maSanPham);
}
