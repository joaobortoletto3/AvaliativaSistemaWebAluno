package com.AlunoSistema.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AlunoSistema.Entity.Usuario;
import com.AlunoSistema.Service.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UsuarioController {
	
	private final UsuarioService usuarioService;
	
	@PostMapping("/cadastrar")
	public String cadastrar (@RequestBody Usuario usuario) {
		return usuarioService.cadastrar(usuario);
	}
	
	@PostMapping("/login")
	public String login (@RequestBody Usuario usuario) {
		return usuarioService.login(usuario);
	}
	
	@GetMapping("/logado")
	public Usuario logado() {
		return usuarioService.logado();
	}

}
