package com.grecco.aulaspring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Consulta {


    @Id
    private Long id;
    private LocalDate dataConsulta;
    private String motivo;
    private  String veterinario;

    @ManyToOne
    private Animal animal;
}
