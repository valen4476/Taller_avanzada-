package com.taller.videojuegos.controller;

import com.taller.videojuegos.entity.Desarrolladora;
import com.taller.videojuegos.service.DesarrolladoraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
public class DesarrolladoraController {

    private final DesarrolladoraService desarrolladoraService;

    public DesarrolladoraController(DesarrolladoraService desarrolladoraService) {
        this.desarrolladoraService = desarrolladoraService;
    }

    @GetMapping
    public ResponseEntity<List<Desarrolladora>> listarTodas() {
        return ResponseEntity.ok(desarrolladoraService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<Desarrolladora> crear(@RequestBody Desarrolladora desarrolladora) {
        return ResponseEntity.status(HttpStatus.CREATED).body(desarrolladoraService.crear(desarrolladora));
    }
}