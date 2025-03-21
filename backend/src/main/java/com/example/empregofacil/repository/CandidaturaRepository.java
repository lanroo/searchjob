package com.example.empregofacil.repository;

import com.example.empregofacil.model.Candidatura;
import com.example.empregofacil.model.StatusCandidatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    List<Candidatura> findByCandidatoId(Long candidatoId);
    
    List<Candidatura> findByVagaId(Long vagaId);
    
    List<Candidatura> findByStatus(StatusCandidatura status);
    
    List<Candidatura> findByVagaIdAndStatus(Long vagaId, StatusCandidatura status);
    
    List<Candidatura> findByCandidatoIdAndStatus(Long candidatoId, StatusCandidatura status);
    
    Optional<Candidatura> findByCandidatoIdAndVagaId(Long candidatoId, Long vagaId);
    
    boolean existsByCandidatoIdAndVagaId(Long candidatoId, Long vagaId);
} 