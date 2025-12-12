package org.example.testmosofty.service;

import org.example.testmosofty.DTO.UserDto;
import org.example.testmosofty.model.User;
import org.example.testmosofty.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.app.mapper.UserMapper;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserDto getById(Long id) {
        User u = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.toDto(u);
    }
    public Long count() {
        return userRepository.count();
    }
    public User save(User user) {
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
