package com.AlunoSistema.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tarefas")
public class Tarefas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private String materia;
    
    @Column(name = "data_entrega")
    private LocalDateTime dataEntrega;
    
    private String prioridade;
    private String status;
}