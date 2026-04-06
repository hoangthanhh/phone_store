package com.phone.store.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BrandRequestDTO {
    @NotBlank(message = "Mã thương hiệu không được để trống")
    @Size(max = 20, message = "Mã thương hiệu không được vượt quá 20 ký tự")
    private String maThuongHieu;

    @NotBlank(message = "Tên thương hiệu không được để trống")
    private String tenThuongHieu;
}
