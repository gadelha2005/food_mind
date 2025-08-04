package com.gadelha.food_mind.controller;

import java.util.List;
import java.util.UUID;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gadelha.food_mind.dto.RefeicaoResponseDTO;
import com.gadelha.food_mind.dto.RefeicaoUpdateDTO;
import com.gadelha.food_mind.dto.RefeicaoRequestDTO;
import com.gadelha.food_mind.service.RefeicaoService;

@RestController
@RequestMapping("/refeicoes")
public class RefeicaoController {
    
    private RefeicaoService refeicaoService;

    public RefeicaoController(RefeicaoService refeicaoService) {
        this.refeicaoService = refeicaoService;
    }

    @PostMapping
    public ResponseEntity<RefeicaoResponseDTO> salvar(@RequestBody RefeicaoRequestDTO refeicaoRequestDTO){
        var refeicao = refeicaoService.save(refeicaoRequestDTO);
        return ResponseEntity.ok(refeicao);
    }

    @GetMapping("user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<RefeicaoResponseDTO>> listarRefeicoesPorUsuario(@PathVariable UUID userId){
        var refeicoes = refeicaoService.findRefeicoesByUserId(userId);
        return ResponseEntity.ok(refeicoes);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RefeicaoResponseDTO> buscarRefeicaoPorId(@PathVariable UUID id){
        var refeicao = refeicaoService.findRefeicaoById(id);
        return ResponseEntity.ok(refeicao);
    } 

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarRefeicaoPeloId(@PathVariable UUID id){
        refeicaoService.deleteRefeicaoById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<RefeicaoResponseDTO> atualizarRefeicao(@PathVariable UUID id , 
        @RequestBody RefeicaoUpdateDTO refeicaoUpdateDTO){
            var refeicaoAtualizada = refeicaoService.updateRefeicao(id, refeicaoUpdateDTO);
            return ResponseEntity.ok(refeicaoAtualizada);
        }
}
