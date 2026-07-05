package com.tchikpo.sports_data_api.repository;

import com.tchikpo.sports_data_api.model.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipeRepository extends JpaRepository<Equipe, String> {
}