package com.phone.store.service;

import com.phone.store.dto.request.ReviewReplyRequestDTO;
import com.phone.store.dto.request.ReviewRequestDTO;
import com.phone.store.dto.response.ReviewResponseDTO;
import com.phone.store.entity.Product;
import com.phone.store.entity.Review;
import com.phone.store.entity.User;
import com.phone.store.mapper.ReviewMapper;
import com.phone.store.repository.ProductRepository;
import com.phone.store.repository.ReviewRepository;
import com.phone.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ReviewMapper reviewMapper;

    // 1. Thêm mới đánh giá
    @Transactional
    public ReviewResponseDTO createReview(ReviewRequestDTO dto) {
        User user = userRepository.findById(dto.getMaUser())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

        Product product = productRepository.findById(dto.getMaSanPham())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm!"));

        Review review = new Review();
        review.setMaDanhGia(dto.getMaDanhGia());
        review.setUser(user);
        review.setProduct(product);
        review.setSoSao(dto.getSoSao());
        review.setNoiDung(dto.getNoiDung());
        review.setNgayDanhGia(LocalDateTime.now());
        review.setPhanHoi("");
        // review.setTrangThai(true); // Đã set default = true ở Entity

        Review savedReview = reviewRepository.save(review);
        return reviewMapper.toResponseDTO(savedReview);
    }

    // 2. Lấy danh sách đánh giá của 1 sản phẩm cho Khách hàng (CHỈ LẤY ĐÁNH GIÁ CHƯA BỊ ẨN)
    public List<ReviewResponseDTO> getReviewsByProduct(String maSanPham) {
        return reviewRepository.findByProduct_MaSanPhamAndTrangThaiTrue(maSanPham).stream()
                .map(reviewMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 3. Phân trang cho Admin
    public Page<ReviewResponseDTO> getReviewsWithPagination(int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayDanhGia");
        Pageable pageable = PageRequest.of(page, size, sort);
        return reviewRepository.findAll(pageable).map(reviewMapper::toResponseDTO);
    }

    // 4. Tìm kiếm đa luồng (Theo mã, tên khách, tên sản phẩm)
    public Page<ReviewResponseDTO> searchReviews(String keyword, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayDanhGia");
        Pageable pageable = PageRequest.of(page, size, sort);
        return reviewRepository.searchReviews(keyword, pageable).map(reviewMapper::toResponseDTO);
    }

    // 5. Admin phản hồi đánh giá
    @Transactional
    public ReviewResponseDTO replyReview(String maDanhGia, ReviewReplyRequestDTO dto) {
        Review existingReview = reviewRepository.findById(maDanhGia)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đánh giá với mã: " + maDanhGia));

        existingReview.setPhanHoi(dto.getPhanHoi());
        Review updatedReview = reviewRepository.save(existingReview);
        return reviewMapper.toResponseDTO(updatedReview);
    }

    // 6. Admin Ẩn/Hiện đánh giá (Công tắc Toggle)
    @Transactional
    public ReviewResponseDTO toggleHideReview(String maDanhGia) {
        Review existingReview = reviewRepository.findById(maDanhGia)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đánh giá với mã: " + maDanhGia));

        // Nếu đang true thì thành false, đang false thì thành true
        existingReview.setTrangThai(!existingReview.getTrangThai());

        Review updatedReview = reviewRepository.save(existingReview);
        return reviewMapper.toResponseDTO(updatedReview);
    }

    // 7. Xóa đánh giá (Admin xóa hẳn hoặc khách tự xóa)
    @Transactional
    public void deleteReview(String id) {
        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy đánh giá để xóa!");
        }
        reviewRepository.deleteById(id);
    }
}