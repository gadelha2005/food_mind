package com.gadelha.food_mind.dto;

import java.util.UUID;

import com.gadelha.food_mind.model.Alimento;

public record AlimentoResponseDTO(
    UUID id,
    String nome,
    Double gramas,
    Double calorias
) {
    public static AlimentoResponseDTO fromEntity(Alimento alimento) {
        return new AlimentoResponseDTO(
            alimento.getId(),
            alimento.getNome(),
            alimento.getGramas(),
            alimento.getCalorias()
        );
    }
}
