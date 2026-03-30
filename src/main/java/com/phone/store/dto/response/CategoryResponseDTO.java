package com.phone.store.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CategoryResponseDTO {
    private String maDanhMuc;
    private String tenDanhMuc;
    private LocalDateTime ngayTao;
}
