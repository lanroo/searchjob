package com.example.empregofacil.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "habilidades")
public class Habilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da habilidade é obrigatório")
    @Column(unique = true)
    private String nome;

    @Column(length = 500)
    private String descricao;
    
    @Enumerated(EnumType.STRING)
    private TipoHabilidade tipo;
    
    @ManyToMany(mappedBy = "habilidades")
    private List<Vaga> vagas = new ArrayList<>();
    
    @ManyToMany(mappedBy = "habilidades")
    private List<Candidato> candidatos = new ArrayList<>();
    
    public Habilidade(String nome, String descricao, TipoHabilidade tipo) {
        this.nome = nome;
        this.descricao = descricao;
        this.tipo = tipo;
    }
} 