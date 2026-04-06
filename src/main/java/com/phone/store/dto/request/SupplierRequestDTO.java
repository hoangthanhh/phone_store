package com.phone.store.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class SupplierRequestDTO {
    @NotBlank(message = "Mã nhà cung cấp ko được để trống")
    @Size(max = 20, message = "Mã nhà cung cấp k được vượt quá 20 ký tự")
    private String maNhaCungCap;

    @NotBlank(message = "Tên nhà cung cấp k được để trống")
    private String tenNhaCungCap;
    private String diaChi;
    private String dienThoai;
}
