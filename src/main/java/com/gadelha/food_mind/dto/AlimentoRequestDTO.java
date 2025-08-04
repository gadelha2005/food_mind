package com.gadelha.food_mind.dto;

import java.util.UUID;

public record AlimentoRequestDTO(
    String nome,
    Double gramas,
    UUID refeicaoId
) {}
