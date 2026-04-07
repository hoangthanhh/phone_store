package com.phone.store.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDTO {
    @NotBlank(message = "Mã user ko được để trống")
    @Size(max = 20, message = "Mã user ko được vượt quá 20 ký tự")
    private String maUser;

    @NotBlank(message = "Tên đăng nhập không được để trống")
    @Size(min = 2, max = 55, message = "Tên đăng nhập phải từ 2 đến 55 ký tự")
    private String tenUser;

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 3, message = "Mật khẩu phải có ít nhất 3 ký tự")
    private String password;

    private String fullName;

    @Email(message = "Email không hợp lệ")
    private String email;

    private String soDienThoai;
}