package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AlunoSistema.Entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

}