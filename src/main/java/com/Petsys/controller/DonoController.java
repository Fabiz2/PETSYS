package com.Petsys.controller;

import com.Petsys.dto.DonoRequest;
import com.Petsys.dto.DonoResponse;
import com.Petsys.service.DonoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dono")
@Tag(name = "Donos")
public class DonoController {

    @Autowired
    private DonoService donoService;

    @PostMapping
    public ResponseEntity<DonoResponse> cadastrar(@RequestBody DonoRequest donoRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(donoService.cadastrar(donoRequest));
    }

    @GetMapping
    public ResponseEntity<List<DonoResponse>> listar(){
        return ResponseEntity.ok(donoService.listar());
    }
}
