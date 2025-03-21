package com.example.empregofacil.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "vagas")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título da vaga é obrigatório")
    private String titulo;

    @NotBlank(message = "A descrição da vaga é obrigatória")
    @Column(length = 2000)
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Usuario empresa;

    @NotBlank(message = "A localização é obrigatória")
    private String localizacao;

    @Enumerated(EnumType.STRING)
    private TipoContrato tipoContrato;

    private BigDecimal salarioMinimo;
    
    private BigDecimal salarioMaximo;

    @Column(length = 500)
    private String requisitos;

    @Column(length = 500)
    private String beneficios;

    @Enumerated(EnumType.STRING)
    private NivelExperiencia nivelExperiencia;

    @ManyToMany
    @JoinTable(
        name = "vaga_habilidades",
        joinColumns = @JoinColumn(name = "vaga_id"),
        inverseJoinColumns = @JoinColumn(name = "habilidade_id")
    )
    private List<Habilidade> habilidades = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private ModalidadeTrabalho modalidadeTrabalho;

    @NotNull(message = "A data de expiração é obrigatória")
    private LocalDateTime dataExpiracao;

    private LocalDateTime dataCriacao;
    
    private LocalDateTime dataAtualizacao;
    
    private boolean ativa = true;
    
    private int numVagas = 1;
    
    @OneToMany(mappedBy = "vaga")
    private List<Candidatura> candidaturas = new ArrayList<>();
    
    @PrePersist
    protected void onCreate() {
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.dataAtualizacao = LocalDateTime.now();
    }
} 