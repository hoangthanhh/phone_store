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


    // 5. Hàm bổ trợ cho logic "Set Null" khi xóa Danh mục/Thương hiệu
    // Trả về List để duyệt vòng lặp set null nhanh hơn Page
    List<Product> findByCategory_MaDanhMuc(String maDanhMuc);
    List<Product> findByBrand_MaThuongHieu(String maThuongHieu);
    List<Product> findBySupplier_MaNhaCungCap(String maNhaCungCap);
}
