package com.grecco.aulaspring.service;

import com.grecco.aulaspring.dto.AnimalRequestDTO;
import com.grecco.aulaspring.dto.AnimalResponseDTO;
import com.grecco.aulaspring.mapper.AnimalMapper;
import com.grecco.aulaspring.model.Animal;
import com.grecco.aulaspring.model.Especie;
import com.grecco.aulaspring.model.Tutor;
import com.grecco.aulaspring.repository.AnimalRepository;
import com.grecco.aulaspring.repository.TutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;
    private final TutorRepository tutorRepository;
    private final AnimalMapper animalMapper;

    public AnimalService(AnimalRepository animalRepository, TutorRepository tutorRepository, AnimalMapper animalMapper) {
        this.animalRepository = animalRepository;
        this.tutorRepository = tutorRepository;
        this.animalMapper = animalMapper;
    }


    public AnimalResponseDTO save(AnimalRequestDTO dto){
        Tutor tutor = tutorRepository.
                findById(dto.getTutorId())
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado"));

        Animal animal = Animal.builder()
                .nome(dto.getNome())
                .idade(dto.getIdade())
                .especie(dto.getEspecie())
                .tutor(tutor)
                .build();

        animal = animalRepository.save(animal);

       return animalMapper.toDTO(animal);
    }


    public List<AnimalResponseDTO> buscarTodos() {

        List<Animal> animals = animalRepository.findAll();
        return animalMapper.toDTOList(animals);
    }


    public AnimalResponseDTO buscarPorId(Long id) {
        Animal animal =  animalRepository.findById(id).orElse(null);

        return animalMapper.toDTO(animal);
    }


    public void deletar(Long id){
        animalRepository.deleteById(id);
    }


    public  AnimalResponseDTO atualizar(Long id, AnimalRequestDTO dto){
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal não encontrado"));

        animal.setNome(dto.getNome());
        animal.setEspecie(dto.getEspecie());
        animal.setIdade(dto.getIdade());

        Tutor tutor = tutorRepository.findById(dto.getTutorId())
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado"));

        animal.setTutor(tutor);

        animal = animalRepository.save(animal);

        return animalMapper.toDTO(animal);

    }
}