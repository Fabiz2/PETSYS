package com.Petsys.dto;

import com.Petsys.model.PetCategoria;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetRequest {
    @Schema(description = "Nome do Pet", example = "Rex")
    private String nome;
    @Schema(description = "Idade do Pet em anos", example = "3")
    private Integer idade;
    @Schema(description = "Categoria do pet (CACHORRO, GATO, HAMSTER OU REPTIL)", example = "CACHORRO")
    private PetCategoria categoria;
    @Schema(description = "Dono do pet", example = "1")
    private Long donoId;

}
