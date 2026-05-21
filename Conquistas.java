package com.AlunoSistema.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "conquistas")
public class Conquistas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    
    @Column(name = "data_conquista")
    private LocalDateTime dataConquista;
    
    private String categoria; 
    private Integer pontuacao;
    private String nivel; 
}