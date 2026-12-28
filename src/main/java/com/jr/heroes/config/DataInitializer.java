package com.jr.heroes.config;

import com.jr.heroes.models.Heroe;
import com.jr.heroes.models.Superpoder;
import com.jr.heroes.services.HeroeService;
import com.jr.heroes.services.SuperpoderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SuperpoderService superpoderService;
    private final HeroeService heroeService;

    public DataInitializer(SuperpoderService superpoderService, HeroeService heroeService) {
        this.superpoderService = superpoderService;
        this.heroeService = heroeService;
    }

    @Override
    public void run(String... args) {
        if (superpoderService.traerTodos().isEmpty() && heroeService.traerTodos().isEmpty()) {
            Superpoder vuelo = crearPoder("Vuelo", 70);
            Superpoder invisibilidad = crearPoder("Invisibilidad", 55);
            Superpoder superFuerza = crearPoder("Súper fuerza", 90);

            crearHeroe("Capitana Volcán", "Latacunga", Arrays.asList(vuelo, superFuerza));
            crearHeroe("Colibrí Veloz", "Quito", Collections.singletonList(vuelo));
            crearHeroe("Sombra Andina", "Cuenca", Collections.singletonList(invisibilidad));
            crearHeroe("Cadete Cóndor", "Ambato", Collections.emptyList());
        }
    }

    private Superpoder crearPoder(String nombre, int nivel) {
        Superpoder sp = new Superpoder();
        sp.setNombre(nombre);
        sp.setNivel(nivel);
        return superpoderService.guardar(sp);
    }

    private void crearHeroe(String alias, String ciudad, List<Superpoder> poderes) {
        Heroe h = new Heroe();
        h.setAlias(alias);
        h.setCiudad(ciudad);
        h.setSuperpoderes(poderes);
        heroeService.guardar(h);
    }
}
