package com.phone.store.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductRequestDTO {
    @NotBlank(message = "Mã sản phẩm không được để trống")
    @Size(max = 20, message = "Mã sản phẩm không được vượt quá 20 ký tự")
    private String maSanPham;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String tenSanPham;
    private String maDanhMuc;    // Chỉ nhận mã ID từ Dropdown
    private String maThuongHieu;  // Chỉ nhận mã ID từ Dropdown
    private String maNhaCungCap;
}
