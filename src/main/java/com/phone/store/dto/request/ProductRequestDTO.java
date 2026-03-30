package com.phone.store.dto.request;

import lombok.Data;

@Data
public class ProductRequestDTO {
    private String maSanPham;
    private String tenSanPham;
    private String maDanhMuc;    // Chỉ nhận mã ID từ Dropdown
    private String maThuongHieu;  // Chỉ nhận mã ID từ Dropdown
    private String maNhaCungCap;
}
