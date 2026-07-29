package com.Petsys.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServicoRequest {
    private Long id;

    private String descricao;

    private BigDecimal preco;

    private Long petId;
}
