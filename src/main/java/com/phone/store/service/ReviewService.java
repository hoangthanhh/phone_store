package com.phone.store.service;

import com.phone.store.dto.request.ReviewReplyRequestDTO;
import com.phone.store.dto.request.ReviewRequestDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.dto.response.ReviewResponseDTO;
import com.phone.store.entity.Category;
import com.phone.store.entity.Product;
import com.phone.store.entity.Review;
import com.phone.store.entity.User;
import com.phone.store.mapper.ReviewMapper;
import com.phone.store.repository.ProductRepository;
import com.phone.store.repository.ReviewRepository;
import com.phone.store.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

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

    @Transactional
    public ReviewResponseDTO createReview(ReviewRequestDTO dto) {

        // 1. Tìm User và Product từ Database dựa trên mã gửi lên
        User user = userRepository.findById(dto.getMaUser())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

        Product product = productRepository.findById(dto.getMaSanPham())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm!"));

        // 2. Quá trình "toEntity" diễn ra ở đây
        Review review = new Review();

        review.setMaDanhGia(generateReviewId());

        review.setUser(user);         // Gán nguyên Object User đã tìm thấy
        review.setProduct(product);   // Gán nguyên Object Product đã tìm thấy
        review.setSoSao(dto.getSoSao());
        review.setNoiDung(dto.getNoiDung());

        review.setNgayDanhGia(LocalDateTime.now());
        review.setPhanHoi("");

        // 3. Lưu xuống Database
        Review savedReview = reviewRepository.save(review);

        return reviewMapper.toResponseDTO(savedReview);
    }

    // Hàm hỗ trợ tự sinh mã Đánh giá (Ví dụ đơn giản dùng UUID)
    private String generateReviewId() {
        return "DG" + System.currentTimeMillis() % 100000;
    }

    @Transactional
    public ReviewResponseDTO updateReview(String maDanhGia, ReviewReplyRequestDTO dto) {

        // 1. Tìm bản ghi gốc đang có trong Database
        Review existingReview = reviewRepository.findById(maDanhGia)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đánh giá với mã: " + maDanhGia));

        // 2. CHỈ cập nhật duy nhất trường phanHoi
        existingReview.setPhanHoi(dto.getPhanHoi());

        // 3. Lưu bản ghi đã được cập nhật xuống Database
        Review updatedReview = reviewRepository.save(existingReview);

        // 4. Trả về DTO để Frontend (trang Admin) cập nhật lại bảng ngay lập tức
        return reviewMapper.toResponseDTO(updatedReview);
    }

    public List<ReviewResponseDTO> getAllReviews() {
        return reviewRepository.findAll().stream()
                .map(reviewMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Page<ReviewResponseDTO> getReviewsWithPagination(int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayDanhGia");

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Review> reviewPage = reviewRepository.findAll(pageable);

        return reviewPage.map(reviewMapper::toResponseDTO);
    }

    public ReviewResponseDTO getReviewById(String id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đánh giá với mã: " + id));
        return reviewMapper.toResponseDTO(review);
    }

    // xóa

}
