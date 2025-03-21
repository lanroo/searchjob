package com.example.empregofacil.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "candidatos")
public class Candidato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(length = 1000)
    private String resumo;

    private String curriculoUrl;
    
    private String linkedinUrl;
    
    private String githubUrl;
    
    private String portfolioUrl;
    
    private LocalDate dataNascimento;
    
    private String formacaoAcademica;
    
    @ManyToMany
    @JoinTable(
        name = "candidato_habilidades",
        joinColumns = @JoinColumn(name = "candidato_id"),
        inverseJoinColumns = @JoinColumn(name = "habilidade_id")
    )
    private List<Habilidade> habilidades = new ArrayList<>();
    
    @OneToMany(mappedBy = "candidato")
    private List<Experiencia> experiencias = new ArrayList<>();
    
    @OneToMany(mappedBy = "candidato")
    private List<Candidatura> candidaturas = new ArrayList<>();
    
    private boolean disponivel = true;
    
    @Enumerated(EnumType.STRING)
    private ModalidadeTrabalho preferenciaModalidade;
    
    private String localizacao;
    
    private String pretensaoSalarial;
    
    public Candidato(Usuario usuario) {
        this.usuario = usuario;
    }
} 