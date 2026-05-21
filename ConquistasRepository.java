package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Conquistas;
import java.util.List;

public interface ConquistasRepository extends JpaRepository<Conquistas, Long> {
    
    List<Conquistas> findByCategoria(String categoria);
    List<Conquistas> findByNivel(String nivel);
}