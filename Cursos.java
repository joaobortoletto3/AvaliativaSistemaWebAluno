package com.AlunoSistema.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cursos")
public class Cursos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String instituicao;
    
    @Column(name = "carga_horaria")
    private Integer cargaHoraria;
    
    private String area;
    private String nivel; 
    private String status;
}