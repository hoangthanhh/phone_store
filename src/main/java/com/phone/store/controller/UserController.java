package com.phone.store.controller;

import com.phone.store.dto.request.UserRequestDTO;
import com.phone.store.dto.request.UserUpdateDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.dto.response.UserResponseDTO;
import com.phone.store.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserRequestDTO loginReq) {
        return ResponseEntity.ok(userService.login(loginReq.getTenUser(), loginReq.getPassword()));
    }

    // 1. GET: Lấy danh sách tất cả người dùng
    // URL: GET http://localhost:8888/api/users
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // 2. Dùng cho Bảng quản lý (Có phân trang & Sắp xếp)
    @GetMapping("/page")
    public ResponseEntity<Page<UserResponseDTO>> getPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(userService.getUsersWithPagination(page, size));
    }

    // 2. GET: Lấy thông tin chi tiết 1 người dùng theo ID
    // URL: GET http://localhost:8888/api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable String id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // 3. POST: Thêm mới người dùng (hoặc Đăng ký)
    // URL: POST http://localhost:8888/api/users
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(userService.createUser(dto));
    }

    // 4. PUT: Cập nhật thông tin người dùng
    // URL: PUT http://localhost:8888/api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UserUpdateDTO dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    // 5. DELETE: Xóa người dùng
    // URL: DELETE http://localhost:8888/api/users/{id}
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteUser(@PathVariable String id) {
//        userService.deleteUser(id);
//        return ResponseEntity.ok("Xóa người dùng thành công!");
//    }
}