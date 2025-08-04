package com.gadelha.food_mind.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gadelha.food_mind.dto.AuthenticationDTO;
import com.gadelha.food_mind.dto.LoginResponseDTO;
import com.gadelha.food_mind.dto.RegisterDTO;
import com.gadelha.food_mind.model.User;
import com.gadelha.food_mind.repository.UserRepository;
import com.gadelha.food_mind.security.TokenService;
import com.gadelha.food_mind.service.AuthenticationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private AuthenticationService authenticationService;

    private UserRepository userRepository;

    private AuthenticationManager authenticationManager;

    private TokenService tokenService;

    

    public AuthenticationController(AuthenticationService authenticationService, UserRepository userRepository,
            AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationService = authenticationService;
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO authenticationDTO){
        var usernamePassword = new UsernamePasswordAuthenticationToken(
            authenticationDTO.email(), authenticationDTO.password());
        var auth = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((User)auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody @Valid RegisterDTO registerDTO){
        if(authenticationService.loadUserByUsername(registerDTO.email()) != null){
            return ResponseEntity.badRequest().build();
        }

        String encryptedPassword = new BCryptPasswordEncoder().encode(registerDTO.password());
        User user = new User(
            registerDTO.nome(), 
            registerDTO.email(), 
            encryptedPassword, 
            registerDTO.userRole());
        userRepository.save(user);
        return ResponseEntity.ok().build();
    }
}
