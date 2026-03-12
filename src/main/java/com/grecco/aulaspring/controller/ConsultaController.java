package com.grecco.aulaspring.controller;


import com.grecco.aulaspring.model.Consulta;
import com.grecco.aulaspring.service.ConsultaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/consulta")
@RestController
public class ConsultaController {

    private final ConsultaService consultaService;

    ConsultaController(ConsultaService consultaService){
        this.consultaService = consultaService;
    }

    @PostMapping
    public  void salvarConsulta(@RequestBody Consulta consulta){
        consultaService.save(consulta);
    }

    @GetMapping
    public List<Consulta> buscarTodasAsConsultas(){
        return consultaService.buscarTodos();
    }

    @GetMapping("/{id}")
    public Consulta buscarConsultaPorId(@PathVariable Long id){
        return consultaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        consultaService.deletar(id);
    }

    @PutMapping("/{id}")
    public Consulta editarConsulta(@PathVariable Long id, @RequestBody Consulta consulta) {
        return consultaService.atualizar(id, consulta);
    }

}
