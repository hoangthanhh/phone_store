package com.phone.store.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ReviewRequestDTO {
    @NotBlank(message = "Mã đánh giá ko được để trống")
    @Size(max = 20, message = "Mã đánh giá ko được vượt quá 20 ký tự")
    private String maDanhGia;

    @NotBlank(message = "Mã user ko đuợc để trống")
    private String maUser;

    @NotBlank(message = "Mã sản phẩm ko được để trống")
    private String maSanPham;

    private Integer soSao;
    private String noiDung;
}
