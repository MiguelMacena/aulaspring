package com.grecco.aulaspring.controller;

import com.grecco.aulaspring.dto.AnimalRequestDTO;
import com.grecco.aulaspring.dto.AnimalResponseDTO;
import com.grecco.aulaspring.model.Animal;
import com.grecco.aulaspring.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/animal")
@RestController
public class AnimalController {

    /// Responsável por receber as requisições HTTP - Post, Get, Put e Delete

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {

        this.animalService = animalService;
    }

    /// Passa responseDTO para Service

    @PostMapping
    public AnimalResponseDTO salvarAnimal(@RequestBody AnimalRequestDTO dto){

        return  animalService.save(dto);
    }

    @GetMapping
    public List<AnimalResponseDTO> buscarTodosAnimais() {

        return animalService.buscarTodos();
    }

    @GetMapping("/{id}")
    public AnimalResponseDTO buscarPorId(@PathVariable Long id) {

        return  animalService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarAnimal(@PathVariable Long id){

        animalService.deletar(id);
    }

    @PutMapping("/{id}")
    public  AnimalResponseDTO atualizarAnimal(@PathVariable Long id, @RequestBody AnimalRequestDTO dto){

        return animalService.atualizar(id, dto);
    }

}
