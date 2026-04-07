package com.phone.store.mapper;

import com.phone.store.dto.request.UserRequestDTO;
import com.phone.store.dto.response.UserResponseDTO;
import com.phone.store.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserMapper {

    // Chuyển từ RequestDTO sang Entity (Dùng khi Thêm mới/Đăng ký)
    public User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;

        return User.builder()
                .maUser(dto.getMaUser())
                .tenUser(dto.getTenUser())
                .password(dto.getPassword())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .soDienThoai(dto.getSoDienThoai())
                .ngayTao(LocalDateTime.now())
                .phanQuyen(User.UserRole.khach_hang)
                .build();
    }

    // Chuyển từ Entity sang ResponseDTO (Dùng khi trả dữ liệu về Web/Admin)
    // có nên trả mk???
    public UserResponseDTO toResponseDTO(User user) {
        if (user == null) return null;

        return UserResponseDTO.builder()
                .maUser(user.getMaUser())
                .tenUser(user.getTenUser())
                .fullName(user.getFullName())
                .avatar(user.getAvatar())
                .email(user.getEmail())
                .phanQuyen(user.getPhanQuyen().name())
                .soDienThoai(user.getSoDienThoai())
                .ngayTao(user.getNgayTao())
                .build();
    }
}