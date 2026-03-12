package com.grecco.aulaspring.service;

import com.grecco.aulaspring.model.Animal;
import com.grecco.aulaspring.model.Especie;
import com.grecco.aulaspring.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService implements EntityService<Animal> {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @Override
    public void save(Animal entity) {
        animalRepository.save(entity);
    }

    @Override
    public List<Animal> buscarTodos() {
        return animalRepository.findAll();
    }

    @Override
    public Animal buscarPorId(Long id) {
        return animalRepository.findById(id).orElse(null);
    }

    @Override
    public void deletar(Long id){
        animalRepository.deleteById(id);
    }

    @Override
    public  Animal atualizar(Long id, Animal animalAtualizado){
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal não encontrado"));

        animal.setNome(animalAtualizado.getNome());
        animal.setEspecie(animalAtualizado.getEspecie());
        animal.setIdade(animalAtualizado.getIdade());
        animal.setTutor(animalAtualizado.getTutor());

        return animalRepository.save(animal);

    }
}