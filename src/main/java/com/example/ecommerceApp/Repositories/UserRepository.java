package com.example.ecommerceApp.Repositories;

import com.example.ecommerceApp.Entities.User;
import com.example.ecommerceApp.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    User findByRole(Role role);
}
