package com.gadelha.food_mind.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "alimentos")
@Data
@NoArgsConstructor
public class Alimento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "gramas")
    private Double gramas;

    @Column(name = "calorias")
    private Double caloriasPor100g;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "refeicao_id")
    private Refeicao refeicao;

    public Alimento(String nome, Double gramas, Double caloriasPor100g, Refeicao refeicao) {
        this.nome = nome;
        this.gramas = gramas;
        this.caloriasPor100g = caloriasPor100g;
        this.refeicao = refeicao;
    }

    public Double getCalorias(){
        return caloriasPor100g * gramas / 100;
    }
    
}
