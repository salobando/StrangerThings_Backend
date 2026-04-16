package com.app.personajes.controller;

import com.app.personajes.model.Personaje;
import com.app.personajes.service.PersonajeService;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/personajes")
@CrossOrigin
public class PersonajeController {
    private final PersonajeService service;

    public PersonajeController(PersonajeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Personaje> obtenerTodos(
            @RequestParam(required = false) String nombre,
            @RequestParam(defaultValue = "asc") String orden
    ) {

        List<Personaje> lista;

        // filtro
        if (nombre != null && !nombre.isEmpty()) {
            lista = service.buscarPorNombre(nombre);
        } else {
            lista = service.obtenerTodos();
        }

        // ordenamiento
        if (orden.equalsIgnoreCase("desc")) {
            lista.sort(Comparator.comparing(Personaje::getNombre).reversed());
        } else {
            lista.sort(Comparator.comparing(Personaje::getNombre));
        }

        return lista;
    }

    // obtener por ID
    @GetMapping("/{id}")
    public Personaje obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Personaje no encontrado"));
    }

    // crear personaje
    @PostMapping
    public Personaje crear(@RequestBody Personaje personaje) {
        return service.guardar(personaje);
    }

    // actualizar personaje
    @PutMapping("/{id}")
    public Personaje actualizar(@PathVariable Long id, @RequestBody Personaje personaje) {
        return service.actualizar(id, personaje);
    }

    // eliminar personaje
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}