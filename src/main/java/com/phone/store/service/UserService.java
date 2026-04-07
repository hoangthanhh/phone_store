package com.phone.store.service;

import com.phone.store.dto.request.UserRequestDTO;
import com.phone.store.dto.request.UserUpdateDTO;
import com.phone.store.dto.response.UserResponseDTO;
import com.phone.store.entity.User;
import com.phone.store.mapper.UserMapper;
import com.phone.store.repository.OrderRepository;
import com.phone.store.repository.ReviewRepository;
import com.phone.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Chỉ cần dùng cái này, bắt buộc các thuộc tính phải là "private final"
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // Thêm 2 repository này để phục vụ logic Xóa an toàn
    private final ReviewRepository reviewRepository;
    private final OrderRepository orderRepository;

    // --- 0. Đăng nhập ---
    public UserResponseDTO login(String username, String password) {
        return userRepository.findByTenUser(username)
                .filter(user -> user.getPassword().equals(password)) // Tạm thời so sánh pass thô
                .map(userMapper::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Tên đăng nhập hoặc mật khẩu không chính xác!"));
    }

    // --- 1. Lấy danh sách tất cả người dùng ---
    public List<UserResponseDTO> getAllUsers() {
        // Tối ưu: Thêm sắp xếp mới nhất lên đầu ngay từ hàm lấy tất cả
        return userRepository.findAll(Sort.by(Sort.Direction.DESC, "ngayTao")).stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // --- 2. Lấy danh sách (Phân trang) ---
    public Page<UserResponseDTO> getUsersWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "ngayTao"));
        return userRepository.findAll(pageable).map(userMapper::toResponseDTO);
    }

    // --- 3. Tìm kiếm theo ID ---
    public UserResponseDTO getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + id));
        return userMapper.toResponseDTO(user);
    }

    // --- 4. Thêm mới người dùng ---
    @Transactional
    public UserResponseDTO createUser(UserRequestDTO dto) {
        // 1. Kiểm tra trùng tên đăng nhập
        if (userRepository.existsByTenUser(dto.getTenUser())) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại!");
        }

        // (Nếu DTO của bạn có cho phép nhập tay maUser từ FE thì nhớ mở comment dòng dưới)
         if (dto.getMaUser() != null && userRepository.existsById(dto.getMaUser())) {
             throw new RuntimeException("Mã người dùng đã tồn tại!");
         }

        // 2. Map dữ liệu (userMapper đã set sẵn phanQuyen = khach_hang)
        User user = userMapper.toEntity(dto);

        // 3. Lưu và trả về
        User savedUser = userRepository.save(user);
        return userMapper.toResponseDTO(savedUser);
    }

    // --- 5. Cập nhật thông tin (Update mọi thứ trừ mã) ---
    @Transactional
    public UserResponseDTO updateUser(String id, UserUpdateDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        // Cập nhật Tên đăng nhập (Kèm check trùng lặp)
        if (dto.getTenUser() != null && !dto.getTenUser().isBlank()) {
            // Nếu đổi sang tên mới mà tên đó đã có người xài -> Báo lỗi
            if (!user.getTenUser().equals(dto.getTenUser()) && userRepository.existsByTenUser(dto.getTenUser())) {
                throw new RuntimeException("Tên đăng nhập đã được sử dụng bởi người khác!");
            }
            user.setTenUser(dto.getTenUser());
        }

        // Cập nhật các trường còn lại
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(dto.getPassword());
        }
        if (dto.getFullName() != null) {
            user.setFullName(dto.getFullName());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }
        if (dto.getSoDienThoai() != null) {
            user.setSoDienThoai(dto.getSoDienThoai());
        }
        if (dto.getAvatar() != null) {
            user.setAvatar(dto.getAvatar());
        }

        // Cập nhật Phân quyền (Nếu có gửi lên)
        if (dto.getPhanQuyen() != null && !dto.getPhanQuyen().isBlank()) {
            try {
                user.setPhanQuyen(User.UserRole.valueOf(dto.getPhanQuyen().toLowerCase()));
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Quyền '" + dto.getPhanQuyen() + "' không hợp lệ!");
            }
        }

        return userMapper.toResponseDTO(userRepository.save(user));
    }

    // --- 6. Xóa người dùng (Logic an toàn doanh nghiệp) ---
    @Transactional
    public void deleteUser(String id) {
        // 1. Kiểm tra vùng cấm (Đã từng review hoặc đã từng mua hàng)
        if (reviewRepository.existsByUser_MaUser(id)) {
            throw new RuntimeException("Không thể xóa! Người dùng này đã từng viết đánh giá.");
        }
        if (orderRepository.existsByUser_MaUser(id)) {
            throw new RuntimeException("Không thể xóa! Người dùng này đã có lịch sử mua hàng.");
        }

        // 2. Lấy user lên
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng để xóa"));

        // 3. Xóa.
        // Nhờ CascadeType.ALL ở 'cart' và 'addresses' trong entity User, Hibernate sẽ tự động xóa luôn Giỏ hàng và Địa chỉ của người này.
        userRepository.delete(user);
    }
}