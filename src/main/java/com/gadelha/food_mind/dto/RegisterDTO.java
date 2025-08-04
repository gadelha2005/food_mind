package com.gadelha.food_mind.dto;

import com.gadelha.food_mind.model.UserRole;

public record RegisterDTO(String nome , String email , String password , UserRole userRole) {
    
}
