package com.Petsys.service;

import com.Petsys.dto.PetRequest;
import com.Petsys.dto.PetResponse;
import com.Petsys.model.Dono;
import com.Petsys.model.Pet;
import com.Petsys.model.PetCategoria;
import com.Petsys.repository.DonoRepository;
import com.Petsys.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private DonoRepository donoRepository;

    public PetResponse cadastrar(PetRequest petRequest){

        Dono dono = donoRepository.findById(petRequest.getDonoId())
                .orElseThrow(()-> new IllegalArgumentException("Dono não encontrado com o ID: " + petRequest.getDonoId()));

        Pet pet = Pet.builder()
                .nome(petRequest.getNome())
                .categoria(petRequest.getCategoria())
                .idade(petRequest.getIdade())
                .dono(dono)
                .build();

        return toResponse(petRepository.save(pet));
    }

    public List<PetResponse> listar(String categoria, String nome, Long id){

        List<Pet> pets;

        if(categoria != null && !categoria.isBlank()){
            pets = petRepository.findByCategoria(PetCategoria.valueOf(categoria.toUpperCase()));
        } else if(nome != null && !nome.isBlank()){
            pets = petRepository.findByNomeContainingIgnoreCase(nome);
        } else if (id != null) {
            Pet pet = petRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Pet não encontrado com o id: " + id
                    ));

            pets = List.of(pet);

        } else {
            pets = petRepository.findAll();
        }

        return pets.stream().map(p -> toResponse(p)).toList();
    }

    private PetResponse toResponse(Pet pet){
        return PetResponse.builder()
                .id(pet.getId())
                .nome(pet.getNome())
                .categoria(pet.getCategoria())
                .idade(pet.getIdade())
                .dtCreated(pet.getDtCreated())
                .donoNome(pet.getDono() != null ? pet.getDono().getNome() : null)
                .build();
    }

    public PetResponse buscarPorId(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pet não encontrado com o ID: " + id));

        return toResponse(pet);
    }

    public void deletar(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pet não encontrado com o ID: " + id));

        petRepository.delete(pet);
    }

}