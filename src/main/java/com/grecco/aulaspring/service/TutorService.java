package com.grecco.aulaspring.service;

import com.grecco.aulaspring.model.Tutor;
import com.grecco.aulaspring.repository.TutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TutorService implements EntityService<Tutor> {

    private final TutorRepository tutorRepository;

    public TutorService(TutorRepository tutorRepository) {
        this.tutorRepository = tutorRepository;
    }

    @Override
    public void save(Tutor entity) {
        tutorRepository.save(entity);
    }

    @Override
    public List<Tutor> buscarTodos() {
        return tutorRepository.findAll();
    }

    @Override
    public Tutor buscarPorId(Long id){
        return  tutorRepository.findById(id).orElse(null);
    }

    @Override
    public void deletar(Long id){
        tutorRepository.deleteById(id);
    }

    @Override
    public  Tutor atualizar(Long id, Tutor tutorAtualizado){
        Tutor tutor = tutorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado"));

        tutor.setAnimais(tutorAtualizado.getAnimais());
        tutor.setCpf(tutorAtualizado.getCpf());
        tutor.setEndereco(tutorAtualizado.getEndereco());
        tutor.setNome(tutorAtualizado.getNome());
        tutor.setDataNascimento(tutorAtualizado.getDataNascimento());
        tutor.setTelefone(tutorAtualizado.getTelefone());
        tutor.setIdade(tutorAtualizado.getIdade());

        return tutorRepository.save(tutor);
    }
}
