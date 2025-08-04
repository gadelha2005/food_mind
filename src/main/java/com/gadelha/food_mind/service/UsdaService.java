package com.gadelha.food_mind.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.gadelha.food_mind.dto.UsdaFoodResponse;
import com.gadelha.food_mind.dto.UsdaFoodResponse.UsdaFood;
import com.gadelha.food_mind.dto.UsdaFoodResponse.UsdaNutrient;

import reactor.core.publisher.Mono;

@Service
public class UsdaService {
    
    private final WebClient webClient;
    private final String apiKey;
    
      public UsdaService(WebClient usdaWebClient, @Value("${usda.api.key}") String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("USDA API key not configured");
        }
        this.webClient = usdaWebClient;
        this.apiKey = apiKey;
    }

    public Mono<Optional<UsdaFood>> buscarAlimento(String nome){
        return webClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/foods/search")
                .queryParam("api_key", apiKey)
                .queryParam("query", nome)
                .queryParam("pageSize", 1)
                .build())
            .retrieve()
            .bodyToMono(UsdaFoodResponse.class)
            .map(response -> response.foods().stream().findFirst())
            .onErrorReturn(Optional.empty());
    }

     public Double extrairCalorias(UsdaFood alimento) {
        return alimento.nutrientes().stream()
                .filter(n -> "Energy".equalsIgnoreCase(n.nomeNutriente()) && "kcal".equalsIgnoreCase(n.unidade()))
                .findFirst()
                .map(UsdaNutrient::valor)
                .orElse(0.0);
    }
    

}
