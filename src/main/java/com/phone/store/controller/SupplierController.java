package com.phone.store.controller;

import com.phone.store.dto.request.SupplierRequestDTO;
import com.phone.store.dto.response.SupplierResponseDTO;
import com.phone.store.service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    // 1. Lấy danh sách tất cả nhà cung cấp
    @GetMapping
    public ResponseEntity<List<SupplierResponseDTO>> getAll() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    // 2. Dùng cho Bảng quản lý (Có phân trang)
    @GetMapping("/page")
    public ResponseEntity<Page<SupplierResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(supplierService.getSuppliersWithPagination(page, size));
    }

    // 3. Lấy chi tiết một nhà cung cấp theo ID
    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(supplierService.getSupplierById(id));
    }

    // 4. Thêm mới (Có try-catch bắt lỗi trùng mã)
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody SupplierRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.createSupplier(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Cập nhật (Có try-catch)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody SupplierRequestDTO dto) {
        try {
            return ResponseEntity.ok(supplierService.updateSupplier(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. Xóa (Có try-catch chặn xóa nếu dính khóa ngoại Sản phẩm)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        try {
            supplierService.deleteSupplier(id);
            return ResponseEntity.ok("Xóa nhà cung cấp thành công.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}