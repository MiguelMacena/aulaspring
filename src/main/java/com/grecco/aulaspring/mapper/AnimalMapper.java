package com.grecco.aulaspring.mapper;


import com.grecco.aulaspring.dto.AnimalRequestDTO;
import com.grecco.aulaspring.dto.AnimalResponseDTO;
import com.grecco.aulaspring.model.Animal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AnimalMapper {

    /// Responsável por passar uma entidade para DTO - feito atráves da lib Mapper


    Animal toEntity(AnimalRequestDTO dto);

    /// Responsável por pegar nome do tutor e inserir no parâmetro tutorNome
    @Mapping(source = "tutor.nome", target = "tutorNome")
    AnimalResponseDTO toDTO(Animal animal);

    List<AnimalResponseDTO> toDTOList(List<Animal> animals);



}
