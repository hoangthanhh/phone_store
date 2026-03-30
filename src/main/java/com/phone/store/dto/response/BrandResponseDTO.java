package com.phone.store.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BrandResponseDTO {
    private String maThuongHieu;
    private String tenThuongHieu;
    private LocalDateTime ngayTao;
}
