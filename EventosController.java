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

import com.AlunoSistema.Entity.Eventos;
import com.AlunoSistema.Service.EventosService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/eventos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EventosController {

    private final EventosService eventosService;

    @PostMapping
    public Eventos criarEvento(@RequestBody Eventos eventos) {
        return eventosService.criarEvento(eventos);
    }

    @GetMapping("/{id}")
    public Eventos buscarEventoPorId(@PathVariable Long id) {
        return eventosService.buscarEventoPorId(id);
    }

    @GetMapping
    public List<Eventos> listarTodosEventos() {
        return eventosService.listarTodosEventos();
    }

    @GetMapping("/tipo/{tipo}")
    public List<Eventos> listarEventosPorTipo(@PathVariable String tipo) {
        return eventosService.listarEventosPorTipo(tipo);
    }

    @GetMapping("/local/{local}")
    public List<Eventos> listarEventosPorLocal(@PathVariable String local) {
        return eventosService.listarEventosPorLocal(local);
    }

    @PutMapping("/{id}")
    public Eventos atualizarEvento(@PathVariable Long id, @RequestBody Eventos eventoAtualizado) {
        return eventosService.atualizarEvento(id, eventoAtualizado);
    }

    @DeleteMapping("/{id}")
    public String deletarEvento(@PathVariable Long id) {
        eventosService.deletarEvento(id);
        return "Evento deletado com sucesso!";
    }
}