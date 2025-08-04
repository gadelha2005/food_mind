package com.gadelha.food_mind.dto;

import java.util.List;
import java.util.UUID;

import com.gadelha.food_mind.model.User;

public record UserResponseDTO(
    UUID id, 
    String nomeCompleto, 
    String email,
    String userRole,
    List<RefeicaoResponseDTO> refeicoes
) {
    public static UserResponseDTO fromEntity(User user) {
        return new UserResponseDTO(
            user.getId(),
            user.getNomeCompleto(),
            user.getEmail(),
            user.getUserRole().name(),
            user.getRefeicoes().stream()
                .map(RefeicaoResponseDTO::fromEntity)
                .toList()
        );
    }
}