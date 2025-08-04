package com.gadelha.food_mind.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.gadelha.food_mind.dto.UserResponseDTO;
import com.gadelha.food_mind.model.User;
import com.gadelha.food_mind.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> list() {
        return userRepository.findAll()
            .stream()
            .map(UserResponseDTO::fromEntity)
            .toList();
    }

    public User findByEmail(String email){
        return userRepository.findUserByEmail(email);
    }
}
