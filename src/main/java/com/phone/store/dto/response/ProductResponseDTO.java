package com.phone.store.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductResponseDTO {
    private String maSanPham;
    private String tenSanPham;
    private String tenDanhMuc;    // Hiện chữ "Iphone" thay vì mã "DM9"
    private String tenThuongHieu; // Hiện chữ "Apple"
    private String tenNhaCungCap;
    private LocalDateTime ngayTao;
}
