package com.AlunoSistema.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AlunoSistema.Entity.Metas;
import com.AlunoSistema.Repository.MetasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetasService {
    
    private final MetasRepository metasRepository;

    public Metas criarMeta(Metas metas) {
        return metasRepository.save(metas);
    }

    public Metas buscarMetaPorId(Long id) {
        return metasRepository.findById(id).orElse(null);
    }

    public List<Metas> listarTodasMetas() {
        return metasRepository.findAll();
    }

    public List<Metas> listarMetasPorCategoria(String categoria) {
        return metasRepository.findByCategoria(categoria);
    }

    public List<Metas> listarMetasPorStatus(String status) {
        return metasRepository.findByStatus(status);
    }

    public Metas atualizarMeta(Long id, Metas metaAtualizada) {
        Metas metaExistente = metasRepository.findById(id).orElse(null);
        
        if (metaExistente != null) {
            metaExistente.setTitulo(metaAtualizada.getTitulo());
            metaExistente.setDescricao(metaAtualizada.getDescricao());
            metaExistente.setCategoria(metaAtualizada.getCategoria());
            metaExistente.setProgresso(metaAtualizada.getProgresso());
            metaExistente.setPrazo(metaAtualizada.getPrazo());
            metaExistente.setStatus(metaAtualizada.getStatus());
            
            return metasRepository.save(metaExistente);
        }
        return null;
    }

    public void deletarMeta(Long id) {
        metasRepository.deleteById(id);
    }
}