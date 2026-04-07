package com.phone.store.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PromotionRequestDTO {
    @NotBlank(message = "Mã khuyến mãi không được để trống")
    @Size(max = 20, message = "Mã khuyến mãi không đuợc vượt quá 20 ký tự")
    private String maKhuyenMai;

    @NotBlank(message = "Tên khuyến mãi ko được để trống")
    private String tenKhuyenMai;

    // THÊM: Bắt buộc phải nhập số tiền giảm giá
    @NotNull(message = "Tiền khuyến mãi không được để trống")
    @Min(value = 0, message = "Tiền khuyến mãi phải lớn hơn hoặc bằng 0")
    private BigDecimal tienKhuyenMai;

    private LocalDateTime ngayBatDau;
    private LocalDateTime ngayKetThuc;
}