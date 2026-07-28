package com.Petsys.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DonoRequest {

    private String nome;

    private String telefone;

    private String email;
}
