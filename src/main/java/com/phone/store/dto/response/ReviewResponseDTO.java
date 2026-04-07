package com.phone.store.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ReviewResponseDTO {
    private String maDanhGia;

    // Hiển thị tên thay vì mã ID để Admin dễ đọc
    private String tenKhachHang;
    private String tenSanPham;

    private Integer soSao;
    private String noiDung;

    // Admin chưa trả lời thì sẽ tự động là null hoặc chuỗi rỗng
    private String phanHoi;

    // Nên bổ sung ngày đánh giá để Admin có thể sắp xếp bài mới nhất lên đầu
    private LocalDateTime ngayDanhGia;

    private Boolean trangThai;
}
