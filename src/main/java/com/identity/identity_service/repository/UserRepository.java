package com.identity.identity_service.repository;

import com.identity.identity_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Spring Data JPA sẽ tự động tạo implement cho interface này ở runtime.
    boolean existsByUsername(String username);
}
