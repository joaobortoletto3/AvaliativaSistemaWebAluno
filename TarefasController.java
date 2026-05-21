package com.AlunoSistema.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AlunoSistema.Entity.Tarefas;
import com.AlunoSistema.Service.TarefasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    public Tarefas criarTarefa(@RequestBody Tarefas tarefas) {
        return tarefasService.criarTarefa(tarefas);
    }

    @GetMapping("/{id}")
    public Tarefas buscarTarefaPorId(@PathVariable Long id) {
        return tarefasService.buscarTarefaPorId(id);
    }

    @GetMapping
    public List<Tarefas> listarTodasTarefas() {
        return tarefasService.listarTodasTarefas();
    }

    @GetMapping("/materia/{materia}")
    public List<Tarefas> listarTarefasPorMateria(@PathVariable String materia) {
        return tarefasService.listarTarefasPorMateria(materia);
    }

    @GetMapping("/prioridade/{prioridade}")
    public List<Tarefas> listarTarefasPorPrioridade(@PathVariable String prioridade) {
        return tarefasService.listarTarefasPorPrioridade(prioridade);
    }

    @PutMapping("/{id}")
    public Tarefas atualizarTarefa(@PathVariable Long id, @RequestBody Tarefas tarefasAtualizada) {
        return tarefasService.atualizarTarefa(id, tarefasAtualizada);
    }

    @DeleteMapping("/{id}")
    public String deletarTarefa(@PathVariable Long id) {
        tarefasService.deletarTarefa(id);
        return "Tarefa deletada com sucesso!";
    }
}