package com.AlunoSistema.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AlunoSistema.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	
	Usuario findByEmail(String email);

}