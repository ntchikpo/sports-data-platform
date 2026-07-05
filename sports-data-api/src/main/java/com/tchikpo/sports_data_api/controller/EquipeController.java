package com.tchikpo.sports_data_api.controller;

import com.tchikpo.sports_data_api.model.Equipe;
import com.tchikpo.sports_data_api.repository.EquipeRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EquipeController {

    private final EquipeRepository equipeRepository;

    // Injection de dépendance : Spring fournit automatiquement une instance d'EquipeRepository
    public EquipeController(EquipeRepository equipeRepository) {
        this.equipeRepository = equipeRepository;
    }

    @GetMapping("/equipes")
    public List<Equipe> getToutesLesEquipes() {
        return equipeRepository.findAll();
    }
}