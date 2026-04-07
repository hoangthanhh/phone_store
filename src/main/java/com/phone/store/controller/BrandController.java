package com.phone.store.controller;

import com.phone.store.dto.request.BrandRequestDTO;
import com.phone.store.dto.response.BrandResponseDTO;
import com.phone.store.service.BrandService;
import jakarta.validation.Valid; // Nhớ import thư viện này
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    // 1. Lấy danh sách tất cả thương hiệu
    @GetMapping
    public ResponseEntity<List<BrandResponseDTO>> getAll() {
        return ResponseEntity.ok(brandService.getAllBrands());
    }

    // 2. Dùng cho Bảng quản lý (Có phân trang & Sắp xếp)
    @GetMapping("/page")
    public ResponseEntity<Page<BrandResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(brandService.getBrandsWithPagination(page, size));
    }

    // 3. Lấy chi tiết một thương hiệu theo ID
    @GetMapping("/{id}")
    public ResponseEntity<BrandResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(brandService.getBrandById(id));
    }

    // 4. Thêm mới (Thêm @Valid)
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody BrandRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(brandService.createBrand(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Cập nhật (Thêm @Valid)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody BrandRequestDTO dto) {
        try {
            return ResponseEntity.ok(brandService.updateBrand(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Xóa (Sửa lại comment và thêm try-catch)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        try {
            brandService.deleteBrand(id);
            return ResponseEntity.ok("Xóa thương hiệu thành công.");
        } catch (RuntimeException e) {
            // Trả về mã lỗi 400 và câu thông báo "Không thể xóa! Đang có sản phẩm..." để FE hiển thị
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}