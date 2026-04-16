package com.app.personajes.repository;

import com.app.personajes.model.Personaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonajeRepository extends JpaRepository<Personaje, Long> {

    //  Buscar por nombre
    List<Personaje> findByNombreContainingIgnoreCase(String nombre);

}