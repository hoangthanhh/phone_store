package com.phone.store.controller;

import com.phone.store.dto.request.ProductVariantRequestDTO;
import com.phone.store.dto.response.ProductVariantResponseDTO;
import com.phone.store.service.ProductVariantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-variants")
@RequiredArgsConstructor
public class ProductVariantController {

    private final ProductVariantService variantService;

    // 1. Lấy tất cả biến thể của 1 sản phẩm (Dành cho trang Chi tiết sản phẩm)
    @GetMapping("/product/{maSanPham}")
    public ResponseEntity<List<ProductVariantResponseDTO>> getByProduct(@PathVariable String maSanPham) {
        return ResponseEntity.ok(variantService.getVariantsByProductId(maSanPham));
    }

    // 2. Thêm mới biến thể
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ProductVariantRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(variantService.createVariant(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 3. Cập nhật
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody ProductVariantRequestDTO dto) {
        try {
            return ResponseEntity.ok(variantService.updateVariant(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 4. Xóa (Bắt lỗi nếu đã nằm trong đơn hàng)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        try {
            variantService.deleteVariant(id);
            return ResponseEntity.ok("Xóa biến thể thành công.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}