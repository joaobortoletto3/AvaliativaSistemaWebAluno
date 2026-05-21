package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Eventos;
import java.util.List;

public interface EventosRepository extends JpaRepository<Eventos, Long> {
    
    List<Eventos> findByTipo(String tipo);
    List<Eventos> findByLocal(String local);
}