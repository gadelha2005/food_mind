package com.gadelha.food_mind.dto;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import com.gadelha.food_mind.model.Refeicao;

public record RefeicaoResponseDTO(
    UUID id,
    String nome,
    LocalTime horario,
    Double caloriasTotais,
    List<AlimentoResponseDTO> alimentos,
    UUID userId
) {
    public static RefeicaoResponseDTO fromEntity(Refeicao refeicao) {
        return new RefeicaoResponseDTO(
            refeicao.getId(),
            refeicao.getNome(),
            refeicao.getHorario(),
            refeicao.getCaloriasTotais(),
            refeicao.getAlimentos() != null ? 
                refeicao.getAlimentos().stream()
                    .map(AlimentoResponseDTO::fromEntity)
                    .toList() : 
                List.of(), 
            refeicao.getUser().getId()
        );
    }
}
