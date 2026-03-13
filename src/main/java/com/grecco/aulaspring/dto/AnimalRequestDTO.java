package com.grecco.aulaspring.dto;

import com.grecco.aulaspring.model.Especie;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnimalRequestDTO {

    /// Responsável pelo controle de dados, controla o Request feito pelo cliente

    private String nome;
    private Integer idade;
    private Especie especie;
    private  Long tutorId;
}
