package com.gadelha.food_mind.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.gadelha.food_mind.dto.AlimentoRequestDTO;
import com.gadelha.food_mind.dto.AlimentoResponseDTO;
import com.gadelha.food_mind.dto.AlimentoUpdateDTO;
import com.gadelha.food_mind.dto.UsdaFoodResponse.UsdaFood;
import com.gadelha.food_mind.model.Alimento;
import com.gadelha.food_mind.model.Refeicao;
import com.gadelha.food_mind.repository.AlimentoRepository;
import com.gadelha.food_mind.repository.RefeicaoRepository;

@Service
public class AlimentoService {
    
    private final AlimentoRepository alimentoRepository;
    private final RefeicaoRepository refeicaoRepository;
    private final UsdaService usdaService;
    
    public AlimentoService(AlimentoRepository alimentoRepository, RefeicaoRepository refeicaoRepository,
            UsdaService usdaService) {
        this.alimentoRepository = alimentoRepository;
        this.refeicaoRepository = refeicaoRepository;
        this.usdaService = usdaService;
    }

    public AlimentoResponseDTO criarAlimento(AlimentoRequestDTO alimentoRequestDTO){
        Refeicao refeicao = refeicaoRepository.findById(alimentoRequestDTO.refeicaoId())
            .orElseThrow(() -> new RuntimeException("Refeição não encontrada!"));
        
        Optional<UsdaFood> alimentoUsda = usdaService.buscarAlimento(alimentoRequestDTO.nome())
            .blockOptional()
            .orElse(Optional.empty());
        
        Double caloriasPor100g = alimentoUsda.map(usdaService :: extrairCalorias)
            .orElse(0.0);
        
        Alimento alimento = new Alimento(
            alimentoRequestDTO.nome(), 
            alimentoRequestDTO.gramas(), 
            caloriasPor100g, 
            refeicao);
        alimento = alimentoRepository.save(alimento);
        return AlimentoResponseDTO.fromEntity(alimento);
        
    }


    public void deletar(UUID id){
        Alimento alimento = alimentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Alimento não encontrado!"));
        alimentoRepository.deleteById(id);
    }

    public AlimentoResponseDTO atualizar(UUID id , AlimentoUpdateDTO alimentoUpdateDTO){
        Alimento alimento = alimentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Alimento não encontrado!"));
        if(!alimento.getNome().equalsIgnoreCase(alimentoUpdateDTO.nome())){
            Optional<UsdaFood> alimentosUsda = usdaService.buscarAlimento(
                alimentoUpdateDTO.nome())
                    .blockOptional()
                    .orElse(Optional.empty());
            
            Double caloriasPor100g = alimentosUsda.map(usdaService :: extrairCalorias)
                .orElse(0.0);
            alimento.setCaloriasPor100g(caloriasPor100g);
            alimento.setNome(alimentoUpdateDTO.nome());
        }
        alimento.setGramas(alimentoUpdateDTO.gramas());
        alimento = alimentoRepository.save(alimento);

        return AlimentoResponseDTO.fromEntity(alimento);
            
    }
    
}
