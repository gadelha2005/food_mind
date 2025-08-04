package com.gadelha.food_mind.dto;

import java.time.LocalTime;
import java.util.UUID;


public record RefeicaoRequestDTO(String nome , LocalTime horario, UUID userId ) {
    
}
