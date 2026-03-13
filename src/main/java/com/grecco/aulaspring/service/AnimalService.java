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

    ///  Responsável pela lógica e controle de dados

    private final AnimalRepository animalRepository;
    private final TutorRepository tutorRepository;
    private final AnimalMapper animalMapper;

    public AnimalService(AnimalRepository animalRepository, TutorRepository tutorRepository, AnimalMapper animalMapper) {
        this.animalRepository = animalRepository;
        this.tutorRepository = tutorRepository;
        this.animalMapper = animalMapper;
    }


    /// Recebe Request do cliente ->
    /// Localiza se o id do tutor é válido ->
    /// Constroe a entidade Animal ->
    /// Salva Animal no repository ->
    /// Passa entidade para ResponseDTO no Mapper e retorna resultado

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


    /// Recebe Request do cliente ->
    /// Lista todos os animais através do findAll ->
    /// Passa lista de animais para ResponseDTO no Mapper e retorna resultado

    public List<AnimalResponseDTO> buscarTodos() {

        List<Animal> animals = animalRepository.findAll();
        return animalMapper.toDTOList(animals);
    }


    /// Recebe Request do cliente ->
    /// Lista todos o animal pelo id passado através do findById ->
    /// Passa animal para ResponseDTO no Mapper e retorna resultado

    public AnimalResponseDTO buscarPorId(Long id) {
        Animal animal =  animalRepository.findById(id).orElse(null);

        return animalMapper.toDTO(animal);
    }


    /// Recebe Request do cliente ->
    /// Deleta animal pelo id passado atráves do deleteById ->

    public void deletar(Long id){
        animalRepository.deleteById(id);
    }


    /// Recebe Request do cliente ->
    /// Localiza animal pelo id passado atráve do findById ->
    /// Altera valores do animal passado pelo RequestDTO ->
    /// Localiza id do tutor e se ele é existente ->
    /// Altera id do tutor ->
    /// Passa animal para ResponseDTO no Mapper e retorna resultado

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