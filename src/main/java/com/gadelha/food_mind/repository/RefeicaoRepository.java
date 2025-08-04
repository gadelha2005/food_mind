package com.gadelha.food_mind.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.gadelha.food_mind.model.Refeicao;
import com.gadelha.food_mind.model.User;

@Repository
public interface RefeicaoRepository extends JpaRepository<Refeicao , UUID> {
    List<Refeicao> findByUser(User user); 
}
