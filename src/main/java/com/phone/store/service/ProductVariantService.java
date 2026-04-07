package com.phone.store.service;

import com.phone.store.dto.request.ProductVariantRequestDTO;
import com.phone.store.dto.response.ProductVariantResponseDTO;
import com.phone.store.entity.Product;
import com.phone.store.entity.ProductVariant;
import com.phone.store.mapper.ProductVariantMapper;
import com.phone.store.repository.CartDetailRepository;
import com.phone.store.repository.OrderDetailRepository;
import com.phone.store.repository.ProductRepository;
import com.phone.store.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductVariantService {

    private final ProductVariantRepository productVariantRepository;
    private final ProductRepository productRepository;

    private final OrderDetailRepository orderDetailRepository;

    private final CartDetailRepository cartDetailRepository;
    private final ProductVariantMapper productVariantMapper;

    // 1. Lấy tất cả biến thể của một sản phẩm (Dùng khi khách hàng vào xem chi tiết 1 cái điện thoại)
    public List<ProductVariantResponseDTO> getVariantsByProductId(String maSanPham) {
        // Cần viết hàm findByProduct_MaSanPham trong ProductVariantRepository
        return productVariantRepository.findByProduct_MaSanPham(maSanPham).stream()
                .map(productVariantMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 2. Thêm mới biến thể
    @Transactional
    public ProductVariantResponseDTO createVariant(ProductVariantRequestDTO dto) {
        if (productVariantRepository.existsById(dto.getMaBienThe())) {
            throw new RuntimeException("Mã biến thể '" + dto.getMaBienThe() + "' đã tồn tại!");
        }

        // Tìm sản phẩm mẹ
        Product product = productRepository.findById(dto.getMaSanPham())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm gốc để thêm biến thể"));

        ProductVariant variant = productVariantMapper.toEntity(dto);
        variant.setProduct(product); // Gán khóa ngoại

        ProductVariant savedVariant = productVariantRepository.save(variant);
        return productVariantMapper.toResponseDTO(savedVariant);
    }

    // 3. Cập nhật biến thể
    @Transactional
    public ProductVariantResponseDTO updateVariant(String id, ProductVariantRequestDTO dto) {
        ProductVariant existingVariant = productVariantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy biến thể"));

        existingVariant.setTenBienThe(dto.getTenBienThe());
        existingVariant.setHinhAnh(dto.getHinhAnh());
        existingVariant.setMauSac(dto.getMauSac());
        existingVariant.setRam(dto.getRam());
        existingVariant.setDungLuong(dto.getDungLuong());
        existingVariant.setGia(dto.getGia());
        existingVariant.setSoLuongKho(dto.getSoLuongKho());

        ProductVariant updatedVariant = productVariantRepository.save(existingVariant);
        return productVariantMapper.toResponseDTO(updatedVariant);
    }

    // 4. Xóa biến thể (Có kiểm tra an toàn)
    @Transactional // Cần Transactional vì có thao tác xóa nhiều bảng
    public void deleteVariant(String id) {
        // 1. Chặn nếu có trong Chi tiết đơn hàng
        if (orderDetailRepository.existsByProductVariant_MaBienThe(id)) {
            throw new RuntimeException("Không thể xóa! Biến thể này đã được khách hàng đặt mua.");
        }

        // 2. Nếu nằm trong Chi tiết giỏ hàng thì xóa sạch trong giỏ trước
        ProductVariant variant = productVariantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy biến thể"));

        if (variant.getCartDetails() != null && !variant.getCartDetails().isEmpty()) {
            // Tùy vào cách bạn cấu hình, có thể dùng repository xóa,
            // hoặc nếu đã có CascadeType.REMOVE ở CartDetail thì nó tự bay màu.
            // Cẩn thận nhất là gọi lệnh xóa trực tiếp:
            cartDetailRepository.deleteAll(variant.getCartDetails());
        }

        // 3. Cuối cùng mới xóa biến thể
        productVariantRepository.delete(variant);
    }
}