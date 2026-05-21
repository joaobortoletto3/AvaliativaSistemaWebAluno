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

import com.AlunoSistema.Entity.Cursos;
import com.AlunoSistema.Service.CursosService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cursos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CursosController {

    private final CursosService cursosService;

    @PostMapping
    public Cursos criarCurso(@RequestBody Cursos cursos) {
        return cursosService.criarCurso(cursos);
    }

    @GetMapping("/{id}")
    public Cursos buscarCursoPorId(@PathVariable Long id) {
        return cursosService.buscarCursoPorId(id);
    }

    @GetMapping
    public List<Cursos> listarTodosCursos() {
        return cursosService.listarTodosCursos();
    }

    @GetMapping("/area/{area}")
    public List<Cursos> listarCursosPorArea(@PathVariable String area) {
        return cursosService.listarCursosPorArea(area);
    }

    @GetMapping("/nivel/{nivel}")
    public List<Cursos> listarCursosPorNivel(@PathVariable String nivel) {
        return cursosService.listarCursosPorNivel(nivel);
    }

    @GetMapping("/instituicao/{instituicao}")
    public List<Cursos> listarCursosPorInstituicao(@PathVariable String instituicao) {
        return cursosService.listarCursosPorInstituicao(instituicao);
    }

    @PutMapping("/{id}")
    public Cursos atualizarCurso(@PathVariable Long id, @RequestBody Cursos cursoAtualizado) {
        return cursosService.atualizarCurso(id, cursoAtualizado);
    }

    @DeleteMapping("/{id}")
    public String deletarCurso(@PathVariable Long id) {
        cursosService.deletarCurso(id);
        return "Curso deletado com sucesso!";
    }
}