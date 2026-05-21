package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Cursos;
import java.util.List;

public interface CursosRepository extends JpaRepository<Cursos, Long> {
    
    List<Cursos> findByArea(String area);
    List<Cursos> findByNivel(String nivel);
    List<Cursos> findByInstituicao(String instituicao);
}