package com.AlunoSistema.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AlunoSistema.Entity.Conquistas;
import com.AlunoSistema.Repository.ConquistasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConquistasService {
    
    private final ConquistasRepository conquistasRepository;

    public Conquistas criarConquista(Conquistas conquistas) {
        return conquistasRepository.save(conquistas);
    }

    public Conquistas buscarConquistaPorId(Long id) {
        return conquistasRepository.findById(id).orElse(null);
    }

    public List<Conquistas> listarTodasConquistas() {
        return conquistasRepository.findAll();
    }

    public List<Conquistas> listarConquistasPorCategoria(String categoria) {
        return conquistasRepository.findByCategoria(categoria);
    }

    public List<Conquistas> listarConquistasPorNivel(String nivel) {
        return conquistasRepository.findByNivel(nivel);
    }

    public Conquistas atualizarConquista(Long id, Conquistas conquistaAtualizada) {
        Conquistas conquistaExistente = conquistasRepository.findById(id).orElse(null);
        
        if (conquistaExistente != null) {
            conquistaExistente.setTitulo(conquistaAtualizada.getTitulo());
            conquistaExistente.setDescricao(conquistaAtualizada.getDescricao());
            conquistaExistente.setDataConquista(conquistaAtualizada.getDataConquista());
            conquistaExistente.setCategoria(conquistaAtualizada.getCategoria());
            conquistaExistente.setPontuacao(conquistaAtualizada.getPontuacao());
            conquistaExistente.setNivel(conquistaAtualizada.getNivel());
            
            return conquistasRepository.save(conquistaExistente);
        }
        return null;
    }

    public void deletarConquista(Long id) {
        conquistasRepository.deleteById(id);
    }
}