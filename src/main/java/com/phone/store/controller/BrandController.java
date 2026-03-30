package com.phone.store.controller;

import com.phone.store.dto.request.BrandRequestDTO;
import com.phone.store.dto.response.BrandResponseDTO;
import com.phone.store.service.BrandService;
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

    // 2. Lấy chi tiết một thương hiệu theo ID
    @GetMapping("/{id}")
    public ResponseEntity<BrandResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(brandService.getBrandById(id));
    }

    // 3. Thêm mới
    @PostMapping
    public ResponseEntity<BrandResponseDTO> create(@RequestBody BrandRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(brandService.createBrand(dto));
    }

    // 4. Cập nhật
    @PutMapping("/{id}")
    public ResponseEntity<BrandResponseDTO> update(@PathVariable String id, @RequestBody BrandRequestDTO dto) {
        return ResponseEntity.ok(brandService.updateBrand(id, dto));
    }

    // 5. Xóa (Xử lý Set Null cho sản phẩm bên trong)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        brandService.deleteBrand(id);
        return ResponseEntity.ok("Xóa thương hiệu thành công.");
    }
}
