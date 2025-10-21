package com.example.ecommerceApp.Services.user;

import com.example.ecommerceApp.Entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    Optional<User>getUserByUsername(String username);
    User createUser(User user);
    void deleteUser(Long id);
}
