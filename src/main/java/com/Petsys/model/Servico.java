package com.Petsys.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private BigDecimal preco;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dtServico;

    @PrePersist
    protected void onCreate(){
        dtServico = LocalDateTime.now();
    }

    @ManyToMany
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;
}
