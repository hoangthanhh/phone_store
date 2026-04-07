package com.phone.store.controller;

import com.phone.store.dto.request.UserRequestDTO;
import com.phone.store.dto.request.UserUpdateDTO;
import com.phone.store.dto.response.UserResponseDTO;
import com.phone.store.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 0. POST: Đăng nhập (Có try-catch bắt lỗi sai pass/user)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserRequestDTO loginReq) {
        try {
            return ResponseEntity.ok(userService.login(loginReq.getTenUser(), loginReq.getPassword()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 1. GET: Lấy danh sách tất cả người dùng
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // 2. GET: Dùng cho Bảng quản lý (Có phân trang & Sắp xếp)
    @GetMapping("/page")
    public ResponseEntity<Page<UserResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(userService.getUsersWithPagination(page, size));
    }

    // 3. GET: Lấy thông tin chi tiết 1 người dùng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(userService.getUserById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 4. POST: Thêm mới người dùng / Đăng ký (Trả về 201 Created và bắt lỗi trùng lặp)
    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. PUT: Cập nhật thông tin người dùng (Bắt lỗi trùng tên đăng nhập mới)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UserUpdateDTO dto) {
        try {
            return ResponseEntity.ok(userService.updateUser(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. DELETE: Xóa người dùng (bắt lỗi vùng cấm)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("Xóa người dùng thành công!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}