package com.grecco.aulaspring.controller;

import com.grecco.aulaspring.model.Animal;
import com.grecco.aulaspring.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/animal")
@RestController
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @PostMapping
    public void salvarAnimal(@RequestBody Animal animal) {
        animalService.save(animal);
    }

    @GetMapping
    public List<Animal> buscarTodosAnimais() {
        return animalService.buscarTodos();
    }

    @GetMapping("/{id}")
    public Animal buscarPorId(@PathVariable Long id) {
        return  animalService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarAnimal(@PathVariable Long id){
        animalService.deletar(id);
    }

    @PutMapping("/{id}")
    public  Animal atualizarAnimal(@PathVariable Long id, @RequestBody Animal animal){
        return animalService.atualizar(id, animal);
    }

}
