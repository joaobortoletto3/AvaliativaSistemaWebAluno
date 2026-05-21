package com.AlunoSistema.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AlunoSistema.Entity.Cursos;
import com.AlunoSistema.Repository.CursosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CursosService {
    
    private final CursosRepository cursosRepository;

    public Cursos criarCurso(Cursos cursos) {
        return cursosRepository.save(cursos);
    }

    public Cursos buscarCursoPorId(Long id) {
        return cursosRepository.findById(id).orElse(null);
    }

    public List<Cursos> listarTodosCursos() {
        return cursosRepository.findAll();
    }

    public List<Cursos> listarCursosPorArea(String area) {
        return cursosRepository.findByArea(area);
    }

    public List<Cursos> listarCursosPorNivel(String nivel) {
        return cursosRepository.findByNivel(nivel);
    }

    public List<Cursos> listarCursosPorInstituicao(String instituicao) {
        return cursosRepository.findByInstituicao(instituicao);
    }

    public Cursos atualizarCurso(Long id, Cursos cursoAtualizado) {
        Cursos cursoExistente = cursosRepository.findById(id).orElse(null);
        
        if (cursoExistente != null) {
            cursoExistente.setNome(cursoAtualizado.getNome());
            cursoExistente.setInstituicao(cursoAtualizado.getInstituicao());
            cursoExistente.setCargaHoraria(cursoAtualizado.getCargaHoraria());
            cursoExistente.setArea(cursoAtualizado.getArea());
            cursoExistente.setNivel(cursoAtualizado.getNivel());
            cursoExistente.setStatus(cursoAtualizado.getStatus());
            
            return cursosRepository.save(cursoExistente);
        }
        return null;
    }

    public void deletarCurso(Long id) {
        cursosRepository.deleteById(id);
    }
}