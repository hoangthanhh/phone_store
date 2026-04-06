package com.phone.store.service;

import com.phone.store.dto.request.UserRequestDTO;
import com.phone.store.dto.request.UserUpdateDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.dto.response.UserResponseDTO;
import com.phone.store.entity.Category;
import com.phone.store.entity.User;
import com.phone.store.mapper.UserMapper;
import com.phone.store.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Tự động inject Repository và Mapper qua Constructor
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    // login
    public UserResponseDTO login(String username, String password) {
        return userRepository.findByTenUser(username)
                .filter(user -> user.getPassword().equals(password)) // So sánh pass thô (tạm thời)
                .map(userMapper::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Tên đăng nhập hoặc mật khẩu không chính xác!"));
    }

    // 1. Lấy danh sách tất cả người dùng (Cho trang Admin của bạn)
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Page<UserResponseDTO> getUsersWithPagination(int page, int size) {
        // 1. Cấu hình Sắp xếp: Trường 'ngayTao', hướng 'DESC' (Giảm dần)
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayTao");

        // 2. Tạo đối tượng Pageable (Lưu ý: Spring tính trang từ 0)
        Pageable pageable = PageRequest.of(page, size, sort);

        // 3. Lấy dữ liệu từ DB
        Page<User> userPage = userRepository.findAll(pageable);

        // 4. Map sang DTO bằng Mapper thủ công của bạn
        return userPage.map(userMapper::toResponseDTO);
    }

    // 2. Tìm kiếm người dùng theo ID (ma_user)
    public UserResponseDTO getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + id));
        return userMapper.toResponseDTO(user);
    }

    // 3. Thêm mới người dùng (Admin tạo hoặc Đăng ký)
    public UserResponseDTO createUser(UserRequestDTO dto) {
        // Kiểm tra trùng lặp tên đăng nhập
        if (userRepository.existsByTenUser(dto.getTenUser())) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại!");
        }

        User user = userMapper.toEntity(dto);

//        // Tự động gen mã user (Ví dụ: US-123456) hoặc dùng UUID
//        String randomId = "US-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
//        user.setMaUser(randomId);

        // Lưu xuống DB
        User savedUser = userRepository.save(user);
        return userMapper.toResponseDTO(savedUser);
    }

    // 4. Cập nhật thông tin người dùng
    public UserResponseDTO updateUser(String id, UserUpdateDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        // Logic: Nếu dto có dữ liệu thì mới set, nếu null thì giữ nguyên giá trị cũ của user
        if (dto.getTenUser() != null && !dto.getTenUser().isBlank()) {
            user.setTenUser(dto.getTenUser());
        }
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
        if (dto.getPhanQuyen() != null) {
            try {
                // Chuyển chuỗi từ DTO thành giá trị Enum tương ứng
                user.setPhanQuyen(User.UserRole.valueOf(dto.getPhanQuyen().toLowerCase()));
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Quyền '" + dto.getPhanQuyen() + "' không hợp lệ!");
            }
        }
        if (dto.getAvatar() != null) {
            user.setAvatar(dto.getAvatar());
        }

        return userMapper.toResponseDTO(userRepository.save(user));
    }

    // 5. Xóa người dùng
//    public void deleteUser(String id) {
//        if (!userRepository.existsById(id)) {
//            throw new RuntimeException("Không tìm thấy người dùng để xóa");
//        }
//        userRepository.deleteById(id);
//    }
}