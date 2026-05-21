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

import com.AlunoSistema.Entity.Conquistas;
import com.AlunoSistema.Service.ConquistasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/conquistas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ConquistasController {

    private final ConquistasService conquistasService;

    @PostMapping
    public Conquistas criarConquista(@RequestBody Conquistas conquistas) {
        return conquistasService.criarConquista(conquistas);
    }

    @GetMapping("/{id}")
    public Conquistas buscarConquistaPorId(@PathVariable Long id) {
        return conquistasService.buscarConquistaPorId(id);
    }

    @GetMapping
    public List<Conquistas> listarTodasConquistas() {
        return conquistasService.listarTodasConquistas();
    }

    @GetMapping("/categoria/{categoria}")
    public List<Conquistas> listarConquistasPorCategoria(@PathVariable String categoria) {
        return conquistasService.listarConquistasPorCategoria(categoria);
    }

    @GetMapping("/nivel/{nivel}")
    public List<Conquistas> listarConquistasPorNivel(@PathVariable String nivel) {
        return conquistasService.listarConquistasPorNivel(nivel);
    }

    @PutMapping("/{id}")
    public Conquistas atualizarConquista(@PathVariable Long id, @RequestBody Conquistas conquistaAtualizada) {
        return conquistasService.atualizarConquista(id, conquistaAtualizada);
    }

    @DeleteMapping("/{id}")
    public String deletarConquista(@PathVariable Long id) {
        conquistasService.deletarConquista(id);
        return "Conquista deletada com sucesso!";
    }
}