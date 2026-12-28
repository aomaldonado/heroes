package com.jr.heroes.controllers;

import com.jr.heroes.models.Superpoder;
import com.jr.heroes.services.SuperpoderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/superpoderes")
public class SuperpoderVistaController {

    private final SuperpoderService superpoderService;

    public SuperpoderVistaController(SuperpoderService superpoderService) {
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("superpoderes", superpoderService.traerTodos());
        return "superpoderes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("superpoder", new Superpoder());
        return "superpoderes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        Superpoder sp = superpoderService.traerUno(id).orElse(new Superpoder());
        model.addAttribute("superpoder", sp);
        return "superpoderes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Superpoder superpoder) {
        if (superpoder.getId() > 0) {
            superpoderService.editar(superpoder.getId(), superpoder);
        } else {
            superpoderService.guardar(superpoder);
        }
        return "redirect:/superpoderes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        superpoderService.eliminar(id);
        return "redirect:/superpoderes";
    }
}
