package com.pokedex.pokedex.controller;

import com.pokedex.pokedex.dto.PokemonRequest;
import com.pokedex.pokedex.model.Pokemon;
import com.pokedex.pokedex.service.PokemonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST: expone endpoints HTTP.
 *
 * Ruta base: /api/pokemons
 * CRUD completo:
 *  - GET    /api/pokemons
 *  - GET    /api/pokemons/{id}
 *  - POST   /api/pokemons
 *  - PUT    /api/pokemons/{id}
 *  - DELETE /api/pokemons/{id}
 *
 * Nota para el informe:
 * - El frontend enviaría formularios (POST/PUT) y el backend guardaría en Mongo Atlas.
 */
@RestController
@RequestMapping("/api/pokemons")
@CrossOrigin(origins = "*") // En clase suele ser suficiente (documentar que en producción se restringiría)
public class PokemonController {

    private final PokemonService service;

    public PokemonController(PokemonService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Pokemon>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/<built-in function id>")
    public ResponseEntity<Pokemon> getById(@PathVariable Integer id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pokemon> create(@Valid @RequestBody PokemonRequest request) {
        Pokemon created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/<built-in function id>")
    public ResponseEntity<Pokemon> update(@PathVariable Integer id, @Valid @RequestBody PokemonRequest request) {
        // Si queréis ser más estrictos: comprobar existencia y devolver 404 si no existe.
        Pokemon updated = service.update(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/<built-in function id>")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
