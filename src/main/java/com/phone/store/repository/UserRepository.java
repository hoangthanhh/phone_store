package com.phone.store.repository;

import com.phone.store.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Dùng để tìm user khi đăng nhập
    Optional<User> findByTenUser(String tenUser);

    // Dùng để kiểm tra trùng lặp khi đăng ký
    boolean existsByTenUser(String tenUser);
}
