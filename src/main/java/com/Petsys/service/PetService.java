package com.Petsys.service;

import com.Petsys.dto.PetRequest;
import com.Petsys.model.Pet;
import com.Petsys.model.PetCategoria;
import com.Petsys.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public Pet cadastrar(PetRequest petRequest){

        Pet pet = Pet.builder()
                .nome(petRequest.getNome())
                .categoria(petRequest.getCategoria())
                .idade(petRequest.getIdade())
                .build();
        return petRepository.save(pet);
    }

    public List<Pet> listar(String categoria, String nome, Long id){

        if (categoria != null && !categoria.isBlank()){
            return petRepository.findByCategoria(PetCategoria.valueOf(categoria.toUpperCase()));
        }else if (nome != null && !nome.isBlank()) {
            return petRepository.findByNomeContainingIgnoreCase(nome);
        } else if (id != null) {
           Pet pet = petRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Pet não encontrado"
                    ));
           return List.of(pet);
        }

        return petRepository.findAll();
    }

    public  void deletar(Long id){
        if (!petRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"Pet não encontrado"
            );
        }

        petRepository.deleteById(id);
    }
}
