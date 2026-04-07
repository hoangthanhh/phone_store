package com.phone.store.repository;

import com.phone.store.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    // 2. Lọc sản phẩm theo Danh mục (Dùng cho Hình 2 - Khách hàng)
    Page<Product> findByCategory_MaDanhMuc(String maDanhMuc, Pageable pageable);

    // 3. Lọc sản phẩm theo Thương hiệu
    Page<Product> findByBrand_MaThuongHieu(String maThuongHieu, Pageable pageable);

    boolean existsByCategory_MaDanhMuc(String maDanhMuc);
    boolean existsByBrand_MaThuongHieu(String maThuongHieu);
    boolean existsBySupplier_MaNhaCungCap(String maNhaCungCap);
}
