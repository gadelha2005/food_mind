package com.gadelha.food_mind.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.gadelha.food_mind.dto.RefeicaoResponseDTO;
import com.gadelha.food_mind.dto.RefeicaoUpdateDTO;
import com.gadelha.food_mind.dto.RefeicaoRequestDTO;
import com.gadelha.food_mind.model.Refeicao;
import com.gadelha.food_mind.model.User;
import com.gadelha.food_mind.repository.RefeicaoRepository;
import com.gadelha.food_mind.repository.UserRepository;

@Service
public class RefeicaoService {
    private final RefeicaoRepository refeicaoRepository;
    private final UserRepository userRepository;

    public RefeicaoService(RefeicaoRepository refeicaoRepository, UserRepository userRepository) {
        this.refeicaoRepository = refeicaoRepository;
        this.userRepository = userRepository;
    }

    public RefeicaoResponseDTO save(RefeicaoRequestDTO refeicaoRequestDTO) {
        User user = userRepository.findById(refeicaoRequestDTO.userId())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Refeicao refeicao = new Refeicao(
            refeicaoRequestDTO.nome(), 
            refeicaoRequestDTO.horario(), 
            user
        );

        refeicaoRepository.save(refeicao);
        return RefeicaoResponseDTO.fromEntity(refeicao);
    }

    public List<RefeicaoResponseDTO> findRefeicoesByUserId(UUID userId) {
        if (userId == null) {
            throw new IllegalArgumentException("ID do usuário não pode ser nulo");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + userId));

        return refeicaoRepository.findByUser(user)
            .stream()
            .map(RefeicaoResponseDTO::fromEntity)
            .toList();
    }

    public RefeicaoResponseDTO findRefeicaoById(UUID id){
        if(id == null){
           throw new IllegalArgumentException("ID da refeição não pode ser nulo"); 
        }

        Refeicao refeicao = refeicaoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Refeição não encontrada com ID: " + id));

        return RefeicaoResponseDTO.fromEntity(refeicao);
    }

    public void deleteRefeicaoById(UUID id){
        if(id == null){
           throw new IllegalArgumentException("ID da refeição não pode ser nulo"); 
        }

        var refeicao = refeicaoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Refeição não encontrada com o Id " + id));
        
        refeicaoRepository.deleteById(refeicao.getId());
        
    }

    public RefeicaoResponseDTO updateRefeicao(UUID id , RefeicaoUpdateDTO refeicaoRequestDTO){
        if (id == null) {
            throw new IllegalArgumentException("ID da refeição não pode ser nulo");
        }

        Refeicao refeicao = refeicaoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID da refeição não pode ser nulo"));

        refeicao.setNome(refeicaoRequestDTO.nome());
        refeicao.setHorario(refeicaoRequestDTO.horario());


        Refeicao refeicaoAtualizada = refeicaoRepository.save(refeicao);
        return RefeicaoResponseDTO.fromEntity(refeicaoAtualizada);
    }

    
}