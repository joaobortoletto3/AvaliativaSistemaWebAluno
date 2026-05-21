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

import com.AlunoSistema.Entity.Metas;
import com.AlunoSistema.Service.MetasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/metas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MetasController {

    private final MetasService metasService;

    @PostMapping
    public Metas criarMeta(@RequestBody Metas metas) {
        return metasService.criarMeta(metas);
    }

    @GetMapping("/{id}")
    public Metas buscarMetaPorId(@PathVariable Long id) {
        return metasService.buscarMetaPorId(id);
    }

    @GetMapping
    public List<Metas> listarTodasMetas() {
        return metasService.listarTodasMetas();
    }

    @GetMapping("/categoria/{categoria}")
    public List<Metas> listarMetasPorCategoria(@PathVariable String categoria) {
        return metasService.listarMetasPorCategoria(categoria);
    }

    @GetMapping("/status/{status}")
    public List<Metas> listarMetasPorStatus(@PathVariable String status) {
        return metasService.listarMetasPorStatus(status);
    }

    @PutMapping("/{id}")
    public Metas atualizarMeta(@PathVariable Long id, @RequestBody Metas metaAtualizada) {
        return metasService.atualizarMeta(id, metaAtualizada);
    }

    @DeleteMapping("/{id}")
    public String deletarMeta(@PathVariable Long id) {
        metasService.deletarMeta(id);
        return "Meta deletada com sucesso!";
    }
}