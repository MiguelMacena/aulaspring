package com.grecco.aulaspring.repository;

import com.grecco.aulaspring.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

///  Responsável por inserir dados ao banco

public interface AnimalRepository extends JpaRepository<Animal, Long> {
}
