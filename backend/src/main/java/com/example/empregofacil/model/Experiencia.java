package com.example.empregofacil.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "experiencias")
public class Experiencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "candidato_id", nullable = false)
    private Candidato candidato;

    @NotBlank(message = "O cargo é obrigatório")
    private String cargo;

    @NotBlank(message = "A empresa é obrigatória")
    private String empresa;

    @Column(length = 1000)
    private String descricao;

    @NotNull(message = "A data de início é obrigatória")
    private LocalDate dataInicio;

    private LocalDate dataFim;

    private boolean atual = false;
    
    @Enumerated(EnumType.STRING)
    private ModalidadeTrabalho modalidadeTrabalho;
    
    private String localizacao;

    public Experiencia(Candidato candidato, String cargo, String empresa, String descricao, 
                      LocalDate dataInicio, LocalDate dataFim, boolean atual,
                      ModalidadeTrabalho modalidadeTrabalho, String localizacao) {
        this.candidato = candidato;
        this.cargo = cargo;
        this.empresa = empresa;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.atual = atual;
        this.modalidadeTrabalho = modalidadeTrabalho;
        this.localizacao = localizacao;
    }
} 