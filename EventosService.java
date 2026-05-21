package com.AlunoSistema.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AlunoSistema.Entity.Eventos;
import com.AlunoSistema.Repository.EventosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventosService {
    
    private final EventosRepository eventosRepository;

    public Eventos criarEvento(Eventos eventos) {
        return eventosRepository.save(eventos);
    }

    public Eventos buscarEventoPorId(Long id) {
        return eventosRepository.findById(id).orElse(null);
    }

    public List<Eventos> listarTodosEventos() {
        return eventosRepository.findAll();
    }

    public List<Eventos> listarEventosPorTipo(String tipo) {
        return eventosRepository.findByTipo(tipo);
    }

    public List<Eventos> listarEventosPorLocal(String local) {
        return eventosRepository.findByLocal(local);
    }

    public Eventos atualizarEvento(Long id, Eventos eventoAtualizado) {
        Eventos eventoExistente = eventosRepository.findById(id).orElse(null);
        
        if (eventoExistente != null) {
            eventoExistente.setNome(eventoAtualizado.getNome());
            eventoExistente.setDescricao(eventoAtualizado.getDescricao());
            eventoExistente.setLocal(eventoAtualizado.getLocal());
            eventoExistente.setData(eventoAtualizado.getData());
            eventoExistente.setHorario(eventoAtualizado.getHorario());
            eventoExistente.setTipo(eventoAtualizado.getTipo());
            
            return eventosRepository.save(eventoExistente);
        }
        return null;
    }

    public void deletarEvento(Long id) {
        eventosRepository.deleteById(id);
    }
}