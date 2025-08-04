package com.gadelha.food_mind.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record NutritionixFoodResponseDTO( 
    @JsonProperty("food_name") String nome,
    @JsonProperty("nf_calories") Double caloriasPor100g,
    @JsonProperty("serving_weight_grams") Double pesoPorcao) {
    
}
