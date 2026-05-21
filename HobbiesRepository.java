package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Hobbies;
import java.util.List;

public interface HobbiesRepository extends JpaRepository<Hobbies, Long> {
    
    List<Hobbies> findByCategoria(String categoria);
    List<Hobbies> findByNivelHabilidade(String nivelHabilidade);
    List<Hobbies> findByPlataforma(String plataforma);
}