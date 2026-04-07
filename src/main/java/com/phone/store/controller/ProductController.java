package com.phone.store.controller;

import com.phone.store.dto.request.ProductRequestDTO;
import com.phone.store.dto.response.ProductResponseDTO;
import com.phone.store.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // 1. Lấy danh sách phân trang (Dành cho Admin/Quản lý)
    @GetMapping("/page")
    public ResponseEntity<Page<ProductResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(productService.getProductsWithPagination(page, size));
    }

    // 2. Lọc theo Danh mục (Dành cho trang chủ khách hàng)
    @GetMapping("/category/{maDanhMuc}")
    public ResponseEntity<Page<ProductResponseDTO>> getByCategory(
            @PathVariable String maDanhMuc,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(productService.getProductsByCategory(maDanhMuc, page, size));
    }

    // 3. Lọc theo Thương hiệu
    @GetMapping("/brand/{maThuongHieu}")
    public ResponseEntity<Page<ProductResponseDTO>> getByBrand(
            @PathVariable String maThuongHieu,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(productService.getProductsByBrand(maThuongHieu, page, size));
    }

    // 4. Lấy chi tiết
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(productService.getProductById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Thêm mới
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ProductRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Cập nhật
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody ProductRequestDTO dto) {
        try {
            return ResponseEntity.ok(productService.updateProduct(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 7. Xóa (Bắt lỗi nếu dính Biến thể/Đánh giá)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok("Xóa sản phẩm thành công.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}