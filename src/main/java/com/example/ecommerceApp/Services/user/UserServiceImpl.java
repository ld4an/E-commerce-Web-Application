package com.example.ecommerceApp.Services.user;

import com.example.ecommerceApp.Entities.User;
import com.example.ecommerceApp.Repositories.UserRepository;
import com.example.ecommerceApp.Role;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    @PostConstruct
    public void createAdmin() {
        User adminAccount = userRepository.findByRole(Role.ADMIN);
        if(adminAccount == null) {
            User user = new User();
            user.setRole(Role.ADMIN);
            user.setUsername("admin");
            user.setEmail("admin@gmail.com");
            user.setPassword(new BCryptPasswordEncoder().encode("admin"));
            user.setCreatedAt(LocalDateTime.now());
            userRepository.save(user);
        }
    }
}
