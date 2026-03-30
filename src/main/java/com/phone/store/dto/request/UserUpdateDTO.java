package com.phone.store.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateDTO {
    private String tenUser;
    private String password;
    private String fullName;
    private String email;
    private String soDienThoai;
    private String phanQuyen;
    private String avatar;
}
