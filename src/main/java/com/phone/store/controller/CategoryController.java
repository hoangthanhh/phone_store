package com.phone.store.controller;

import com.phone.store.dto.request.CategoryRequestDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // 1. Lấy danh sách tất cả danh mục
    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAll() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    // 2. Dùng cho Bảng quản lý (Có phân trang)
    @GetMapping("/page")
    public ResponseEntity<Page<CategoryResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(categoryService.getCategoriesWithPagination(page, size));
    }

    // 3. Lấy chi tiết một danh mục theo ID
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }

    // 4. Thêm mới (Có try-catch bắt lỗi trùng mã)
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CategoryRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Cập nhật (Có try-catch)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody CategoryRequestDTO dto) {
        try {
            return ResponseEntity.ok(categoryService.updateCategory(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Xóa (Có try-catch chặn xóa nếu dính khóa ngoại Sản phẩm)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        try {
            categoryService.deleteCategory(id);
            return ResponseEntity.ok("Xóa danh mục thành công.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}