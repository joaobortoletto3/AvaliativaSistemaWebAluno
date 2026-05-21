package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Tarefas;
import java.util.List;

public interface TarefasRepository extends JpaRepository<Tarefas, Long> {
    
   
    List<Tarefas> findByMateria(String materia);
    List<Tarefas> findByPrioridade(String prioridade);
    List<Tarefas> findByStatus(String status);
}