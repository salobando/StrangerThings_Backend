package com.app.personajes.service;
import com.app.personajes.model.Personaje;
import com.app.personajes.repository.PersonajeRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PersonajeService {

    private final PersonajeRepository repository;

    public PersonajeService(PersonajeRepository repository) {
        this.repository = repository;
    }

    // Obtener todos (con cache)
    @Cacheable("personajes")
    public List<Personaje> obtenerTodos() {
        return repository.findAll();
    }

    // Buscar por ID
    public Optional<Personaje> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    // Buscar por nombre (con cache)
    @Cacheable("personajes_nombre")
    public List<Personaje> buscarPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre);
    }

    // Guardar
    @CacheEvict(value = {"personajes", "personajes_nombre"}, allEntries = true)
    public Personaje guardar(Personaje personaje) {
        personaje.setCreatedAt(LocalDateTime.now());
        return repository.save(personaje);
    }

    // Actualizar
    @CacheEvict(value = {"personajes", "personajes_nombre"}, allEntries = true)
    public Personaje actualizar(Long id, Personaje nuevo) {
        return repository.findById(id).map(p -> {
            p.setNombre(nuevo.getNombre());
            p.setIdentificacion(nuevo.getIdentificacion());
            p.setTipo(nuevo.getTipo());
            p.setEstado(nuevo.getEstado());
            p.setImagen(nuevo.getImagen());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Personaje no encontrado"));
    }

    // Eliminar
    @CacheEvict(value = {"personajes", "personajes_nombre"}, allEntries = true)
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}