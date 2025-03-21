package com.example.empregofacil.repository;

import com.example.empregofacil.model.Candidato;
import com.example.empregofacil.model.ModalidadeTrabalho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CandidatoRepository extends JpaRepository<Candidato, Long> {
    Optional<Candidato> findByUsuarioId(Long usuarioId);
    
    List<Candidato> findByDisponivelTrue();
    
    List<Candidato> findByPreferenciaModalidade(ModalidadeTrabalho modalidadeTrabalho);
    
    List<Candidato> findByLocalizacaoContainingIgnoreCase(String localizacao);
    
    @Query("SELECT c FROM Candidato c JOIN c.habilidades h WHERE h.id = :habilidadeId")
    List<Candidato> findByHabilidade(@Param("habilidadeId") Long habilidadeId);
    
    @Query("SELECT c FROM Candidato c JOIN c.usuario u WHERE u.nome LIKE %:nome%")
    List<Candidato> findByNomeContaining(@Param("nome") String nome);
    
    @Query("SELECT DISTINCT c FROM Candidato c JOIN c.candidaturas cand WHERE cand.vaga.id = :vagaId")
    List<Candidato> findByVagaId(@Param("vagaId") Long vagaId);
} 