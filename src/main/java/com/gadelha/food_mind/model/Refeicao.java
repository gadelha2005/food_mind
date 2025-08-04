package com.gadelha.food_mind.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "refeicoes")
@Data
@NoArgsConstructor
public class Refeicao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "horario")
    private LocalTime horario;

    @OneToMany(mappedBy = "refeicao", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Alimento> alimentos = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    

   public Refeicao(String nome, LocalTime horario, User user) {
        this.nome = nome;
        this.horario = horario;
        this.user = user;
        this.alimentos = new ArrayList<>(); 
    }



    public Double getCaloriasTotais() {
        if (alimentos == null || alimentos.isEmpty()) {
            return 0.0;
        }

        return alimentos.stream()
            .mapToDouble(Alimento::getCalorias)
            .sum();
    }
}



