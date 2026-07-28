package com.Petsys.dto;

import com.Petsys.model.PetCategoria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PetResponse {
    private Long id;
    private String nome;
    private PetCategoria categoria;
    private Integer idade;
    private LocalDateTime dtCreated;
    private String donoNome;
}
