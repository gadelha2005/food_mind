package com.gadelha.food_mind.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UsdaFoodResponse(
    @JsonProperty("foods")
    List<UsdaFood> foods
) {
   public record UsdaFood(
    @JsonProperty("description") 
    String nome,
    
    @JsonProperty("foodNutrients") 
    List<UsdaNutrient> nutrientes) {
   } 

   public record UsdaNutrient( 
    @JsonProperty("nutrientName") 
    String nomeNutriente,
    
    @JsonProperty("value") 
    Double valor,
    
    @JsonProperty("unitName") 
    String unidade) {
   }
}
