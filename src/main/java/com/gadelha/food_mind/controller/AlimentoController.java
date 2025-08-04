package com.gadelha.food_mind.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gadelha.food_mind.dto.AlimentoRequestDTO;
import com.gadelha.food_mind.dto.AlimentoResponseDTO;
import com.gadelha.food_mind.dto.AlimentoUpdateDTO;
import com.gadelha.food_mind.service.AlimentoService;

@RestController
@RequestMapping("/alimentos")
public class AlimentoController {
    
    private final AlimentoService alimentoService;

    public AlimentoController(AlimentoService alimentoService) {
        this.alimentoService = alimentoService;
    }

    @PostMapping
    public ResponseEntity<AlimentoResponseDTO> criar(@RequestBody AlimentoRequestDTO dto) {
        AlimentoResponseDTO response = alimentoService.criarAlimento(dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id){
        alimentoService.deletar(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<AlimentoResponseDTO> atualizar(
        @PathVariable UUID id , @RequestBody AlimentoUpdateDTO alimentoUpdateDTO){
            AlimentoResponseDTO response = alimentoService.atualizar(id, alimentoUpdateDTO);
            return ResponseEntity.ok(response);
        }



}
