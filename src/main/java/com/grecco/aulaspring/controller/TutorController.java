package com.grecco.aulaspring.controller;

import com.grecco.aulaspring.model.Tutor;
import com.grecco.aulaspring.service.TutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/tutor")
@RestController
public class TutorController {

    private final TutorService tutorService;

    public TutorController(TutorService tutorService) {
        this.tutorService = tutorService;
    }

    @PostMapping
    public void salvarTutor(@RequestBody Tutor tutor) {
         tutorService.save(tutor);
    }

    @GetMapping
    public List<Tutor> buscarTodosTutores() {
        return tutorService.buscarTodos();
    }

    @GetMapping("/{id}")
    public Tutor buscarTutorPorId(@PathVariable Long id){
        return tutorService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        tutorService.deletar(id);
    }

    @PutMapping("/{id}")
    public  Tutor atualizarTutor(@PathVariable Long id, @RequestBody Tutor tutor){
        return  tutorService.atualizar(id, tutor);
    }

}
