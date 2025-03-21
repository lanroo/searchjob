package com.example.javafirst.repository;

import com.example.javafirst.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Query methods personalizados
    List<Tarefa> findByConcluida(boolean concluida);
    List<Tarefa> findByTituloContaining(String titulo);
} 