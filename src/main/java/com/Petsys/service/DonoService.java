package com.Petsys.service;

import com.Petsys.dto.DonoRequest;
import com.Petsys.dto.DonoResponse;
import com.Petsys.model.Dono;
import com.Petsys.repository.DonoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class DonoService {

    @Autowired
    private DonoRepository donoRepository;

    public DonoResponse cadastrar(DonoRequest donoRequest){
        Dono dono = Dono.builder()
                .nome(donoRequest.getNome())
                .telefone(donoRequest.getTelefone())
                .email(donoRequest.getEmail())
                .build();

        Dono saved = donoRepository.save(dono);

        return toResponseDTO(saved);
    }

    public List<DonoResponse> listar(){
        List<Dono> donos = donoRepository.findAll();

        return donos.stream().map(d -> toResponseDTO(d)).toList();
    }

    public DonoResponse toResponseDTO(Dono dono){
        List<String> nomePets = dono.getPets() != null
                ? dono.getPets().stream().map(i -> i.getNome()).toList()
                : Collections.emptyList();

        return DonoResponse.builder()
                .id(dono.getId())
                .nome(dono.getNome())
                .telefone(dono.getTelefone())
                .pets(nomePets)
                .build();
    }
}
