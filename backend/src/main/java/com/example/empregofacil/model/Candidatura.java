package com.example.empregofacil.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "candidaturas", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"candidato_id", "vaga_id"})
       })
public class Candidatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "candidato_id", nullable = false)
    private Candidato candidato;

    @ManyToOne
    @JoinColumn(name = "vaga_id", nullable = false)
    private Vaga vaga;

    private LocalDateTime dataCandidatura;

    @Enumerated(EnumType.STRING)
    private StatusCandidatura status;
    
    private String observacoes;
    
    private LocalDateTime dataUltimaAtualizacao;
    
    @PrePersist
    protected void onCreate() {
        this.dataCandidatura = LocalDateTime.now();
        this.dataUltimaAtualizacao = LocalDateTime.now();
        if (this.status == null) {
            this.status = StatusCandidatura.PENDENTE;
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.dataUltimaAtualizacao = LocalDateTime.now();
    }
    
    public Candidatura(Candidato candidato, Vaga vaga) {
        this.candidato = candidato;
        this.vaga = vaga;
        this.status = StatusCandidatura.PENDENTE;
        this.dataCandidatura = LocalDateTime.now();
        this.dataUltimaAtualizacao = LocalDateTime.now();
    }
} 