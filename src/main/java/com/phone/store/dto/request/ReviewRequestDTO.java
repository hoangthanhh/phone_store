package com.phone.store.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReviewRequestDTO {
    @NotBlank(message = "Mã user ko đuợc để trống")
    private String maUser;

    @NotBlank(message = "Mã sản phẩm ko được để trống")
    private String maSanPham;

    private Integer soSao;
    private String noiDung;
}
