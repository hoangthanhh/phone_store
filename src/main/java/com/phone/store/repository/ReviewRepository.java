package com.phone.store.repository;

import com.phone.store.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, String> {

    // Tìm kiếm đa luồng: Quét qua Mã Đánh giá, Tên Khách hàng (FullName hoặc TenUser), Tên Sản phẩm
    @Query("SELECT r FROM Review r WHERE " +
            "LOWER(r.maDanhGia) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(r.user.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(r.user.tenUser) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(r.product.tenSanPham) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Review> searchReviews(@Param("keyword") String keyword, Pageable pageable);

    // Dành cho FE trang khách hàng: Chỉ lấy các đánh giá chưa bị ẩn của 1 sản phẩm
    List<Review> findByProduct_MaSanPhamAndTrangThaiTrue(String maSanPham);

    boolean existsByProduct_MaSanPham(String maSanPham);
    boolean existsByUser_MaUser(String maUser);
}