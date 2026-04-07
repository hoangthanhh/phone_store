package com.phone.store.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    public void deleteOrder(String id) {
        // Chặn hẳn không cho xóa
        throw new RuntimeException("BẢO MẬT: Không được phép xóa dữ liệu đơn hàng dưới mọi hình thức!");
    }
}
