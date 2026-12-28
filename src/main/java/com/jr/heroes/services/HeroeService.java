package com.jr.heroes.services;

import com.jr.heroes.models.Heroe;
import com.jr.heroes.models.Superpoder;
import com.jr.heroes.repository.HeroeRepository;
import com.jr.heroes.repository.SuperpoderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HeroeService {

    private final HeroeRepository heroeRepository;
    private final SuperpoderRepository superpoderRepository;

    public HeroeService(HeroeRepository heroeRepository, SuperpoderRepository superpoderRepository) {
        this.heroeRepository = heroeRepository;
        this.superpoderRepository = superpoderRepository;
    }

    public List<Heroe> traerTodos() {
        return heroeRepository.findAll();
    }

    public Optional<Heroe> traerUno(int id) {
        return heroeRepository.findById(id);
    }

    public List<Heroe> buscarPorPoder(String nombre) {
        return heroeRepository.findBySuperpoderesNombre(nombre);
    }

    public Heroe guardar(Heroe heroe) {
        heroe.setSuperpoderes(resolverSuperpoderes(heroe.getSuperpoderes()));
        return heroeRepository.save(heroe);
    }

    public Optional<Heroe> editar(int id, Heroe datos) {
        return heroeRepository.findById(id).map(heroe -> {
            heroe.setAlias(datos.getAlias());
            heroe.setCiudad(datos.getCiudad());
            heroe.setSuperpoderes(resolverSuperpoderes(datos.getSuperpoderes()));
            return heroeRepository.save(heroe);
        });
    }

    public boolean eliminar(int id) {
        if (heroeRepository.existsById(id)) {
            heroeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private List<Superpoder> resolverSuperpoderes(List<Superpoder> lista) {
        List<Superpoder> resueltos = new ArrayList<>();
        if (lista != null) {
            for (Superpoder sp : lista) {
                if (sp != null && sp.getId() > 0) {
                    superpoderRepository.findById(sp.getId()).ifPresent(resueltos::add);
                }
            }
        }
        return resueltos;
    }
}
