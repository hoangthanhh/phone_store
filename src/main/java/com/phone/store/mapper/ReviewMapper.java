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

                // Ưu tiên lấy FullName (nếu khách có nhập), không thì lấy Tên đăng nhập
                // (Chắc chắn entity.getUser() không bao giờ null nhờ logic chặn xóa)
                .tenKhachHang(entity.getUser().getFullName() != null
                        ? entity.getUser().getFullName()
                        : entity.getUser().getTenUser())

                // Chắc chắn entity.getProduct() không bao giờ null
                .tenSanPham(entity.getProduct().getTenSanPham())

                .soSao(entity.getSoSao())
                .noiDung(entity.getNoiDung())
                .phanHoi(entity.getPhanHoi())
                .ngayDanhGia(entity.getNgayDanhGia())
                .trangThai(entity.getTrangThai())
                .build();
    }
}