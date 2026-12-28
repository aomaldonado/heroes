package com.jr.heroes.controllers;

import com.jr.heroes.models.Heroe;
import com.jr.heroes.models.Superpoder;
import com.jr.heroes.services.HeroeService;
import com.jr.heroes.services.SuperpoderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/heroes")
public class HeroeVistaController {

    private final HeroeService heroeService;
    private final SuperpoderService superpoderService;

    public HeroeVistaController(HeroeService heroeService, SuperpoderService superpoderService) {
        this.heroeService = heroeService;
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("titulo", "Héroes");
        model.addAttribute("heroes", heroeService.traerTodos());
        model.addAttribute("busqueda", "");
        return "heroes/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam String nombre, Model model) {
        model.addAttribute("titulo", "Héroes con el poder: " + nombre);
        model.addAttribute("heroes", heroeService.buscarPorPoder(nombre));
        model.addAttribute("busqueda", nombre);
        return "heroes/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable int id, Model model) {
        Heroe heroe = heroeService.traerUno(id).orElse(null);
        if (heroe == null) {
            return "redirect:/heroes";
        }
        model.addAttribute("heroe", heroe);
        return "heroes/detalle";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("heroe", new Heroe());
        model.addAttribute("superpoderes", superpoderService.traerTodos());
        return "heroes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        Heroe heroe = heroeService.traerUno(id).orElse(new Heroe());
        model.addAttribute("heroe", heroe);
        model.addAttribute("superpoderes", superpoderService.traerTodos());
        return "heroes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Heroe heroe,
                          @RequestParam(name = "superpoderIds", required = false) List<Integer> superpoderIds) {
        List<Superpoder> seleccionados = new ArrayList<>();
        if (superpoderIds != null) {
            for (Integer spId : superpoderIds) {
                superpoderService.traerUno(spId).ifPresent(seleccionados::add);
            }
        }
        heroe.setSuperpoderes(seleccionados);

        if (heroe.getId() > 0) {
            heroeService.editar(heroe.getId(), heroe);
        } else {
            heroeService.guardar(heroe);
        }
        return "redirect:/heroes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        heroeService.eliminar(id);
        return "redirect:/heroes";
    }
}
