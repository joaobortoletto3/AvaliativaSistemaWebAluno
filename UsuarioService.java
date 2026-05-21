package com.AlunoSistema.Service;

import org.springframework.stereotype.Service;
import com.AlunoSistema.Entity.Usuario;
import com.AlunoSistema.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
	
	private final UsuarioRepository usuarioRepository;
	
	private Usuario usuarioLogado;
	
	public String cadastrar(Usuario usuario) {
		Usuario usuarioExistente = usuarioRepository.findByEmail(usuario.getEmail());
		
		if(usuarioExistente != null) {
			return "Email já cadastrado";
		}
		usuarioRepository.save(usuario);
		return "Usuário cadastrado";
	}
	
	public String login(Usuario usuario) {
		Usuario usuarioBanco = usuarioRepository.findByEmail(usuario.getEmail());
		
		if(usuarioBanco == null) {
			return "Usuário não encontrado";
		}
		
		if (!usuarioBanco.getSenha().equals(usuario.getSenha())) {
			return "Senha incorreta";
		}
		
		usuarioLogado = usuarioBanco;
		return "Login realizado";	
	}
	
	public Usuario logado() {
		return usuarioLogado;
	}

}