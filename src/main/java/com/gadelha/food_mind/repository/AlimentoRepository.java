package com.gadelha.food_mind.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gadelha.food_mind.model.Alimento;

@Repository
public interface AlimentoRepository extends JpaRepository<Alimento , UUID>{
    
}
