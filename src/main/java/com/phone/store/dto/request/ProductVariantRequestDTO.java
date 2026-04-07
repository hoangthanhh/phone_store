package com.phone.store.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductVariantRequestDTO {
    @NotBlank(message = "Mã biến thể ko được đê trống")
    @Size(max = 20, message = "Mã biến thể ko dc vượt quá 20 ký tự")
    private String maBienThe;

    @NotBlank(message = "Mã sản phẩm ko được để trống")
    private String maSanPham;

    @NotBlank(message = "Tên biến thể ko được để trống")
    private String tenBienThe;

    private String hinhAnh;
    private String mauSac;
    private String ram;
    private String dungLuong;

    @NotNull(message = "Giá không được để trống")
    @Min(value = 0, message = "Giá phải lớn hơn hoặc bằng 0")
    private BigDecimal gia;

    @Min(value = 0, message = "Số lượng kho phải lớn hơn hoặc baằng 0")
    private int soLuongKho;
}
