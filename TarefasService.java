package com.AlunoSistema.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AlunoSistema.Entity.Tarefas;
import com.AlunoSistema.Repository.TarefasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TarefasService {
    
    private final TarefasRepository tarefasRepository;

    public Tarefas criarTarefa(Tarefas tarefas) {
        return tarefasRepository.save(tarefas);
    }

    public Tarefas buscarTarefaPorId(Long id) {
        return tarefasRepository.findById(id).orElse(null);
    }

    public List<Tarefas> listarTodasTarefas() {
        return tarefasRepository.findAll();
    }

    public List<Tarefas> listarTarefasPorMateria(String materia) {
        return tarefasRepository.findByMateria(materia);
    }

    public List<Tarefas> listarTarefasPorPrioridade(String prioridade) {
        return tarefasRepository.findByPrioridade(prioridade);
    }

    public List<Tarefas> listarTarefasPorStatus(String status) {
        return tarefasRepository.findByStatus(status);
    }

    public Tarefas atualizarTarefa(Long id, Tarefas tarefasAtualizada) {
        Tarefas tarefaExistente = tarefasRepository.findById(id).orElse(null);
        
        if (tarefaExistente != null) {
            tarefaExistente.setTitulo(tarefasAtualizada.getTitulo());
            tarefaExistente.setDescricao(tarefasAtualizada.getDescricao());
            tarefaExistente.setMateria(tarefasAtualizada.getMateria());
            tarefaExistente.setDataEntrega(tarefasAtualizada.getDataEntrega());
            tarefaExistente.setPrioridade(tarefasAtualizada.getPrioridade());
            tarefaExistente.setStatus(tarefasAtualizada.getStatus());
            
            return tarefasRepository.save(tarefaExistente);
        }
        return null;
    }

    public void deletarTarefa(Long id) {
        tarefasRepository.deleteById(id);
    }
}