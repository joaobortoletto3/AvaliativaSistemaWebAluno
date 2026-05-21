package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Metas;
import java.util.List;

public interface MetasRepository extends JpaRepository<Metas, Long> {
    
    List<Metas> findByCategoria(String categoria);
    List<Metas> findByStatus(String status);
}