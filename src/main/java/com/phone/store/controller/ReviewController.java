package com.phone.store.controller;

import com.phone.store.dto.request.ReviewReplyRequestDTO;
import com.phone.store.dto.request.ReviewRequestDTO;
import com.phone.store.dto.response.ReviewResponseDTO;
import com.phone.store.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // 1. Thêm mới đánh giá (Khách hàng)
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ReviewRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.createReview(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Lấy danh sách đánh giá của 1 sản phẩm (Cho trang chủ - Chỉ hiện các bài không bị ẩn)
    @GetMapping("/product/{maSanPham}")
    public ResponseEntity<List<ReviewResponseDTO>> getByProduct(@PathVariable String maSanPham) {
        return ResponseEntity.ok(reviewService.getReviewsByProduct(maSanPham));
    }

    // 3. Phân trang & Tìm kiếm cho Admin (Tìm theo mã, tên khách, tên sản phẩm)
    @GetMapping("/page")
    public ResponseEntity<Page<ReviewResponseDTO>> getPaging(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        // Nếu có chữ khóa tìm kiếm thì gọi hàm Search, nếu không có thì gọi hàm lấy tất cả
        if (keyword != null && !keyword.trim().isEmpty()) {
            return ResponseEntity.ok(reviewService.searchReviews(keyword.trim(), page, size));
        }
        return ResponseEntity.ok(reviewService.getReviewsWithPagination(page, size));
    }

    // 4. Admin phản hồi đánh giá
    @PutMapping("/{id}/reply")
    public ResponseEntity<?> replyReview(@PathVariable String id, @Valid @RequestBody ReviewReplyRequestDTO dto) {
        try {
            return ResponseEntity.ok(reviewService.replyReview(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Admin Ẩn/Hiện đánh giá
    @PatchMapping("/{id}/toggle-hide")
    public ResponseEntity<?> toggleHideReview(@PathVariable String id) {
        try {
            return ResponseEntity.ok(reviewService.toggleHideReview(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Xóa đánh giá
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        try {
            reviewService.deleteReview(id);
            return ResponseEntity.ok("Xóa đánh giá thành công.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}