package com.example.telefonos.controller;

import com.example.telefonos.dto.*;
import com.example.telefonos.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("telefono")
public class TelefonoWS {

    @Autowired
    private TelefonoService service;

    @GetMapping
    public ResponseEntity<?> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody TelefonoRequestDTO dto){
        return ResponseEntity.status(201).body(service.guardar(dto));
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> buscar(@RequestParam int id){
        return ResponseEntity.ok(service.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id, @Valid @RequestBody TelefonoRequestDTO dto){
        return ResponseEntity.ok(service.editar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id){
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{marca}")
    public ResponseEntity<?> buscarMarca(@PathVariable String marca){
        return ResponseEntity.ok(service.buscarMarca(marca));
    }

    @GetMapping("/categoria")
    public ResponseEntity<?> buscarCategoria(@RequestParam String categoria){
        return ResponseEntity.ok(service.buscarCategoria(categoria));
    }

}
