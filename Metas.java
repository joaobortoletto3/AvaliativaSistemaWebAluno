package com.AlunoSistema.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "metas")
public class Metas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private String categoria; 
    
    private Integer progresso;
    
    @Column(name = "prazo")
    private LocalDateTime prazo;
    
    private String status;
}