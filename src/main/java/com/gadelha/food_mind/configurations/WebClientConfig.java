package com.gadelha.food_mind.configurations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    
    @Value("${usda.api.url}")
    private String usdaApiUrl;
    
    @Bean
    public WebClient usdaWebClient() {
        return WebClient.builder()
                .baseUrl(usdaApiUrl)
                .build();
    }
}