package com.grecco.aulaspring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnimalResponseDTO {

    private  Long id;
    private  String nome;
    private  Integer idade;
    private String especie;
    private  String tutorNome;

}
