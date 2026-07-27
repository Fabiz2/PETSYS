package com.Petsys.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private Integer idade;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dtCreated;

    @Column(nullable = false)
    private PetCategoria categoria;

    @PrePersist
    protected void onCreated(){
        dtCreated = LocalDateTime.now();
    }
}
