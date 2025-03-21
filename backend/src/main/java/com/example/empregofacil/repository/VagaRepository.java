package com.example.empregofacil.repository;

import com.example.empregofacil.model.ModalidadeTrabalho;
import com.example.empregofacil.model.NivelExperiencia;
import com.example.empregofacil.model.TipoContrato;
import com.example.empregofacil.model.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VagaRepository extends JpaRepository<Vaga, Long> {
    List<Vaga> findByAtivaTrue();
    
    List<Vaga> findByTituloContainingIgnoreCase(String titulo);
    
    List<Vaga> findByEmpresaId(Long empresaId);
    
    List<Vaga> findByLocalizacaoContainingIgnoreCase(String localizacao);
    
    List<Vaga> findByDataExpiracaoAfter(LocalDateTime data);
    
    List<Vaga> findByModalidadeTrabalho(ModalidadeTrabalho modalidadeTrabalho);
    
    List<Vaga> findByTipoContrato(TipoContrato tipoContrato);
    
    List<Vaga> findByNivelExperiencia(NivelExperiencia nivelExperiencia);
    
    @Query("SELECT v FROM Vaga v JOIN v.habilidades h WHERE h.id = :habilidadeId AND v.ativa = true")
    List<Vaga> findByHabilidade(@Param("habilidadeId") Long habilidadeId);
    
    @Query("SELECT v FROM Vaga v WHERE v.salarioMinimo >= :minimo AND v.salarioMaximo <= :maximo AND v.ativa = true")
    List<Vaga> findBySalarioRange(@Param("minimo") Double minimo, @Param("maximo") Double maximo);
} 