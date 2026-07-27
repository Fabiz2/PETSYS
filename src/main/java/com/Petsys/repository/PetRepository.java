package com.Petsys.repository;

import com.Petsys.model.Pet;
import com.Petsys.model.PetCategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository <Pet, Long> {
    List<Pet> findByCategoria(PetCategoria categoria);

    List<Pet> findByNomeContainingIgnoreCase(String nome);

}
