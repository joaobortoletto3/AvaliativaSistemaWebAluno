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

import com.AlunoSistema.Entity.Hobbies;
import com.AlunoSistema.Service.HobbiesService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/hobbies")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class HobbiesController {

    private final HobbiesService hobbiesService;

    @PostMapping
    public Hobbies criarHobby(@RequestBody Hobbies hobbies) {
        return hobbiesService.criarHobby(hobbies);
    }

    @GetMapping("/{id}")
    public Hobbies buscarHobbyPorId(@PathVariable Long id) {
        return hobbiesService.buscarHobbyPorId(id);
    }

    @GetMapping
    public List<Hobbies> listarTodosHobbies() {
        return hobbiesService.listarTodosHobbies();
    }

    @GetMapping("/categoria/{categoria}")
    public List<Hobbies> listarHobbiesPorCategoria(@PathVariable String categoria) {
        return hobbiesService.listarHobbiesPorCategoria(categoria);
    }

    @GetMapping("/nivelHabilidade/{nivelHabilidade}")
    public List<Hobbies> listarHobbiesPorNivelHabilidade(@PathVariable String nivelHabilidade) {
        return hobbiesService.listarHobbiesPorNivelHabilidade(nivelHabilidade);
    }

    @GetMapping("/plataforma/{plataforma}")
    public List<Hobbies> listarHobbiesPorPlataforma(@PathVariable String plataforma) {
        return hobbiesService.listarHobbiesPorPlataforma(plataforma);
    }

    @PutMapping("/{id}")
    public Hobbies atualizarHobby(@PathVariable Long id, @RequestBody Hobbies hobbyAtualizado) {
        return hobbiesService.atualizarHobby(id, hobbyAtualizado);
    }

    @DeleteMapping("/{id}")
    public String deletarHobby(@PathVariable Long id) {
        hobbiesService.deletarHobby(id);
        return "Hobby deletado com sucesso!";
    }
}