package com.Petsys.service;

import com.Petsys.dto.ServicoRequest;
import com.Petsys.dto.ServicoResponse;
import com.Petsys.model.Pet;
import com.Petsys.model.Servico;
import com.Petsys.repository.PetRepository;
import com.Petsys.repository.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {
    @Autowired
    private ServicoRepository servicoRepository;

    @Autowired
    private PetRepository petRepository;

    public ServicoResponse cadastrar(ServicoRequest servicoRequest) {

        Pet pet = petRepository.findById(servicoRequest.getPetId())
                .orElseThrow(() -> new IllegalArgumentException("Pet não encontrado com o ID: " + servicoRequest.getPetId()));

        Servico servico = Servico.builder()
                .descricao(servicoRequest.getDescricao())
                .preco(servicoRequest.getPreco())
                .pet(pet)
                .build();

        return toResponse(servicoRepository.save(servico));
    }

    public List<ServicoResponse> listar() {
        return servicoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private ServicoResponse toResponse(Servico servico) {
        return ServicoResponse.builder()
                .id(servico.getId())
                .descricao(servico.getDescricao())
                .preco(servico.getPreco())
                .dtServico(servico.getDtServico())
                .nomeDoPet(servico.getPet() != null ? servico.getPet().getNome() : null)
                .build();
    }

}
