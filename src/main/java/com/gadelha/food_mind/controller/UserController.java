package com.gadelha.food_mind.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gadelha.food_mind.dto.UserResponseDTO;
import com.gadelha.food_mind.model.User;
import com.gadelha.food_mind.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponseDTO>> listarUsuarios(){
        var users = userService.list();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<UserResponseDTO> getMe(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        var user = userService.findByEmail(email);
        return ResponseEntity.ok(UserResponseDTO.fromEntity((User)user));
    }
}
