package com.grecco.aulaspring.service;

import com.grecco.aulaspring.model.Consulta;
import com.grecco.aulaspring.repository.ConsultaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultaService implements EntityService<Consulta> {

    private final ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository){
        this.consultaRepository= consultaRepository;
    }

    @Override
    public void save(Consulta entity) {
        consultaRepository.save(entity);
    }

    @Override
    public List<Consulta> buscarTodos(){
        return consultaRepository.findAll();
    }

    @Override
    public Consulta buscarPorId(Long id){
        return  consultaRepository.findById(id).orElse(null);
    }

    @Override
    public void deletar(Long id){
        consultaRepository.deleteById(id);
    }

    @Override
    public Consulta atualizar(Long id, Consulta consultaAtualizada){
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        consulta.setDataConsulta(consultaAtualizada.getDataConsulta());
        consulta.setAnimal(consultaAtualizada.getAnimal());
        consulta.setMotivo(consultaAtualizada.getMotivo());
        consulta.setVeterinario(consultaAtualizada.getVeterinario());

        return consultaRepository.save(consulta);
    }


}
