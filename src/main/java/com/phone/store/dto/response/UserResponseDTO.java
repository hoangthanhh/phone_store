package com.phone.store.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class UserResponseDTO {
    private String maUser;
    private String tenUser;
    // có nên trả mk???
    private String fullName;
    private String avatar;
    private String email;
    private String phanQuyen;
    private String soDienThoai;
    private LocalDateTime ngayTao;

}