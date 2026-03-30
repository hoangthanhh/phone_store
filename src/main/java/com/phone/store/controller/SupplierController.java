package com.phone.store.controller;


import com.phone.store.dto.request.SupplierRequestDTO;
import com.phone.store.dto.response.SupplierResponseDTO;
import com.phone.store.entity.Supplier;
import com.phone.store.service.SupplierService;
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
    // 1. Lấy danh sách tất cả ncc
    @GetMapping
    public ResponseEntity<List<SupplierResponseDTO>> getAll() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    // 2. Dùng cho Bảng quản lý (Có phân trang & Sắp xếp)
    @GetMapping("/page")
    public ResponseEntity<Page<SupplierResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(supplierService.getSuppliersWithPagination(page, size));
    }

    // 2. Lấy chi tiết theo ID
    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(supplierService.getSupplierById(id));
    }

    // 3. Thêm mới
    @PostMapping
    public ResponseEntity<SupplierResponseDTO> create(@RequestBody SupplierRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.createSupplier(dto));
    }

    // 4. Cập nhật
    @PutMapping("/{id}")
    public ResponseEntity<SupplierResponseDTO> update(@PathVariable String id, @RequestBody SupplierRequestDTO dto) {
        return ResponseEntity.ok(supplierService.updateSupplier(id, dto));
    }

    // 5. Xóa (Xử lý Set Null cho sản phẩm bên trong)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.ok("Xóa nhà cung cấp thành công.");
    }
}
