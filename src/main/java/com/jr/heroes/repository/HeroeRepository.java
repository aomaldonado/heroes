package com.jr.heroes.repository;

import com.jr.heroes.models.Heroe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeroeRepository extends JpaRepository<Heroe, Integer> {

    List<Heroe> findBySuperpoderesNombre(String nombre);
}
