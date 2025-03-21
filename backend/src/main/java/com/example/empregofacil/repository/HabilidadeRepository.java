package com.example.empregofacil.repository;

import com.example.empregofacil.model.Habilidade;
import com.example.empregofacil.model.TipoHabilidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HabilidadeRepository extends JpaRepository<Habilidade, Long> {
    Optional<Habilidade> findByNome(String nome);
    
    List<Habilidade> findByNomeContainingIgnoreCase(String nome);
    
    List<Habilidade> findByTipo(TipoHabilidade tipo);
    
    boolean existsByNome(String nome);
} 