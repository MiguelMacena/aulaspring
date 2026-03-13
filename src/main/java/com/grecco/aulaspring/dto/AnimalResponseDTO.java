package com.grecco.aulaspring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnimalResponseDTO {

    /// Responsável pelo controle de dados, controla o Response retornado para o cliente

    private  Long id;
    private  String nome;
    private  Integer idade;
    private String especie;
    private  String tutorNome;

}
