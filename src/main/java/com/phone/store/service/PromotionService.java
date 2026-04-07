package com.phone.store.service;

import com.phone.store.dto.request.PromotionRequestDTO;
import com.phone.store.dto.response.PromotionResponseDTO;
import com.phone.store.entity.Promotion;
import com.phone.store.mapper.PromotionMapper;
import com.phone.store.repository.OrderRepository;
import com.phone.store.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final PromotionMapper promotionMapper;

    private final OrderRepository orderRepository;

    // --- HÀM KIỂM TRA LOGIC DÙNG CHUNG ---
    private void validateDates(LocalDateTime ngayBatDau, LocalDateTime ngayKetThuc) {
        if (ngayBatDau != null && ngayKetThuc != null) {
            // Nếu ngày kết thúc diễn ra trước hoặc bằng ngày bắt đầu thì báo lỗi
            if (!ngayKetThuc.isAfter(ngayBatDau)) {
                throw new RuntimeException("Ngày kết thúc phải diễn ra sau ngày bắt đầu!");
            }
        }
    }

    // 1. Lấy tất cả (Không phân trang)
    public List<PromotionResponseDTO> getAllPromotions() {
        // Sắp xếp mặc định theo ngày bắt đầu mới nhất
        return promotionRepository.findAll(Sort.by(Sort.Direction.DESC, "ngayBatDau")).stream()
                .map(promotionMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 2. Lấy danh sách (Có phân trang)
    public Page<PromotionResponseDTO> getPromotionsWithPagination(int page, int size) {
        // Sắp xếp giảm dần theo ngày bắt đầu để mã mới nhất hiện lên đầu
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayBatDau");
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Promotion> promotionPage = promotionRepository.findAll(pageable);

        return promotionPage.map(promotionMapper::toResponseDTO);
    }

    // 3. Tìm theo ID
    public PromotionResponseDTO getPromotionById(String id) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã khuyến mãi: " + id));
        return promotionMapper.toResponseDTO(promotion);
    }

    // 4. Thêm mới
    @Transactional
    public PromotionResponseDTO createPromotion(PromotionRequestDTO dto) {
        // Kiểm tra mã trùng
        if (promotionRepository.existsById(dto.getMaKhuyenMai())) {
            throw new RuntimeException("Mã khuyến mãi '" + dto.getMaKhuyenMai() + "' đã tồn tại!");
        }

        // Kiểm tra logic ngày tháng
        validateDates(dto.getNgayBatDau(), dto.getNgayKetThuc());

        // Map sang Entity (Lúc này mapper đang set tạm là 'con')
        Promotion promotion = promotionMapper.toEntity(dto);

        // --- THÊM LOGIC CHECK TRẠNG THÁI CHO HÀM THÊM MỚI ---
        if (dto.getNgayKetThuc() != null && dto.getNgayKetThuc().isBefore(LocalDateTime.now())) {
            promotion.setTrangThaiKhuyenMai(Promotion.PromotionStatus.het);
        } else {
            promotion.setTrangThaiKhuyenMai(Promotion.PromotionStatus.con);
        }

        Promotion savedPromotion = promotionRepository.save(promotion);
        return promotionMapper.toResponseDTO(savedPromotion);
    }

    // 5. Cập nhật
    @Transactional
    public PromotionResponseDTO updatePromotion(String id, PromotionRequestDTO dto) {
        // Tìm bản ghi cũ
        Promotion existingPromotion = promotionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã khuyến mãi để cập nhật"));

        // Kiểm tra logic ngày tháng của dữ liệu mới gửi lên
        validateDates(dto.getNgayBatDau(), dto.getNgayKetThuc());

        // Cập nhật thông tin (KHÔNG cập nhật ID vì nó là khóa chính)
        existingPromotion.setTenKhuyenMai(dto.getTenKhuyenMai());
        existingPromotion.setTienKhuyenMai(dto.getTienKhuyenMai());
        existingPromotion.setNgayBatDau(dto.getNgayBatDau());
        existingPromotion.setNgayKetThuc(dto.getNgayKetThuc());

        // Nếu ngày kết thúc mới mà nhỏ hơn ngày hiện tại -> Hệ thống có thể tự động đổi trạng thái thành "het"
        if (dto.getNgayKetThuc() != null && dto.getNgayKetThuc().isBefore(LocalDateTime.now())) {
            existingPromotion.setTrangThaiKhuyenMai(Promotion.PromotionStatus.het);
        } else {
            existingPromotion.setTrangThaiKhuyenMai(Promotion.PromotionStatus.con);
        }

        Promotion updatedPromotion = promotionRepository.save(existingPromotion);
        return promotionMapper.toResponseDTO(updatedPromotion);
    }

    public void deletePromotion(String id) {
        if (orderRepository.existsByPromotion_MaKhuyenMai(id)) {
            throw new RuntimeException("Không thể xóa! Đã có đơn hàng áp dụng mã khuyến mãi này.");
        }
        promotionRepository.deleteById(id);
    }
}