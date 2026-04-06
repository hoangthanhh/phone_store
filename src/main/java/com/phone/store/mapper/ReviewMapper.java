package com.phone.store.mapper;

import com.phone.store.dto.response.ReviewResponseDTO;
import com.phone.store.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {
    public ReviewResponseDTO toResponseDTO(Review entity) {
        if (entity == null) return null;

        return ReviewResponseDTO.builder()
                .maDanhGia(entity.getMaDanhGia())

                .tenKhachHang(entity.getUser() != null
                        ? entity.getUser().getFullName()
                        : "Khách hàng ẩn danh")

                // Lấy tên Sản phẩm
                .tenSanPham(entity.getProduct() != null
                        ? entity.getProduct().getTenSanPham()
                        : "Sản phẩm không xác định")

                .soSao(entity.getSoSao())
                .noiDung(entity.getNoiDung())
                .phanHoi(entity.getPhanHoi())
                .ngayDanhGia(entity.getNgayDanhGia())
                .build();
    }
}
