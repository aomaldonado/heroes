package com.jr.heroes.controllers;

import com.jr.heroes.models.Superpoder;
import com.jr.heroes.services.SuperpoderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/superpoder")
public class SuperpoderRestController {

    private final SuperpoderService superpoderService;

    public SuperpoderRestController(SuperpoderService superpoderService) {
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public List<Superpoder> listar() {
        return superpoderService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Superpoder> traerUno(@PathVariable int id) {
        return superpoderService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Superpoder> guardar(@RequestBody Superpoder superpoder) {
        Superpoder nuevo = superpoderService.guardar(superpoder);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Superpoder> editar(@PathVariable int id, @RequestBody Superpoder superpoder) {
        return superpoderService.editar(id, superpoder)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (superpoderService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
