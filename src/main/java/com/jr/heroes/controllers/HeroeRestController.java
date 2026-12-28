package com.jr.heroes.controllers;

import com.jr.heroes.models.Heroe;
import com.jr.heroes.services.HeroeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/heroe")
public class HeroeRestController {

    private final HeroeService heroeService;

    public HeroeRestController(HeroeService heroeService) {
        this.heroeService = heroeService;
    }

    @GetMapping
    public List<Heroe> listar() {
        return heroeService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Heroe> traerUno(@PathVariable int id) {
        return heroeService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/poder")
    public List<Heroe> buscarPorPoder(@RequestParam String nombre) {
        return heroeService.buscarPorPoder(nombre);
    }

    @PostMapping
    public ResponseEntity<Heroe> guardar(@RequestBody Heroe heroe) {
        Heroe nuevo = heroeService.guardar(heroe);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Heroe> editar(@PathVariable int id, @RequestBody Heroe heroe) {
        return heroeService.editar(id, heroe)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (heroeService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
