package com.AlunoSistema.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "hobbies")
public class Hobbies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String categoria; 
    private String plataforma;
    
    @Column(name = "tempo_semanal")
    private Integer tempoSemanal;
    
    @Column(name = "nivel_habilidade")
    private String nivelHabilidade;
    
    private String status;
}