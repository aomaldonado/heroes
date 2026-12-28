package com.jr.heroes.services;

import com.jr.heroes.models.Superpoder;
import com.jr.heroes.repository.SuperpoderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SuperpoderService {

    private final SuperpoderRepository superpoderRepository;

    public SuperpoderService(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

    public List<Superpoder> traerTodos() {
        return superpoderRepository.findAll();
    }

    public Optional<Superpoder> traerUno(int id) {
        return superpoderRepository.findById(id);
    }

    public Superpoder guardar(Superpoder superpoder) {
        return superpoderRepository.save(superpoder);
    }

    public Optional<Superpoder> editar(int id, Superpoder datos) {
        return superpoderRepository.findById(id).map(sp -> {
            sp.setNombre(datos.getNombre());
            sp.setNivel(datos.getNivel());
            return superpoderRepository.save(sp);
        });
    }

    public boolean eliminar(int id) {
        if (superpoderRepository.existsById(id)) {
            superpoderRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
