package com.AlunoSistema.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AlunoSistema.Entity.Hobbies;
import com.AlunoSistema.Repository.HobbiesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HobbiesService {
    
    private final HobbiesRepository hobbiesRepository;

    public Hobbies criarHobby(Hobbies hobbies) {
        return hobbiesRepository.save(hobbies);
    }

    public Hobbies buscarHobbyPorId(Long id) {
        return hobbiesRepository.findById(id).orElse(null);
    }

    public List<Hobbies> listarTodosHobbies() {
        return hobbiesRepository.findAll();
    }

    public List<Hobbies> listarHobbiesPorCategoria(String categoria) {
        return hobbiesRepository.findByCategoria(categoria);
    }

    public List<Hobbies> listarHobbiesPorNivelHabilidade(String nivelHabilidade) {
        return hobbiesRepository.findByNivelHabilidade(nivelHabilidade);
    }

    public List<Hobbies> listarHobbiesPorPlataforma(String plataforma) {
        return hobbiesRepository.findByPlataforma(plataforma);
    }

    public Hobbies atualizarHobby(Long id, Hobbies hobbyAtualizado) {
        Hobbies hobbyExistente = hobbiesRepository.findById(id).orElse(null);
        
        if (hobbyExistente != null) {
            hobbyExistente.setNome(hobbyAtualizado.getNome());
            hobbyExistente.setCategoria(hobbyAtualizado.getCategoria());
            hobbyExistente.setPlataforma(hobbyAtualizado.getPlataforma());
            hobbyExistente.setTempoSemanal(hobbyAtualizado.getTempoSemanal());
            hobbyExistente.setNivelHabilidade(hobbyAtualizado.getNivelHabilidade());
            hobbyExistente.setStatus(hobbyAtualizado.getStatus());
            
            return hobbiesRepository.save(hobbyExistente);
        }
        return null;
    }

    public void deletarHobby(Long id) {
        hobbiesRepository.deleteById(id);
    }
}