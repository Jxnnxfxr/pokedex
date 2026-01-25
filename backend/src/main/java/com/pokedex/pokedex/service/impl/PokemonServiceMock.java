package com.pokedex.pokedex.service.impl;

import com.pokedex.pokedex.dto.PokemonRequest;
import com.pokedex.pokedex.model.Pokemon;
import com.pokedex.pokedex.service.PokemonService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implementación MOCK (en memoria).
 *
 * Sirve para:
 * - demostrar el CRUD aunque MongoDB no esté disponible
 * - hacer capturas de Postman/Swagger sin depender de Atlas
 *
 * Se activa con el perfil 'mock'.
 */
@Service
@Profile("mock")
public class PokemonServiceMock implements PokemonService {

    // "Base de datos" en memoria: id -> pokemon
    private final Map<Integer, Pokemon> store = new ConcurrentHashMap<>();

    public PokemonServiceMock() {
        // Datos iniciales para que GET /api/pokemons muestre algo desde el minuto 1
        store.put(1, new Pokemon(1, "Bulbasaur", "Macho", 110, List.of("Planta", "Veneno"), "Tranquilo", "pokemon tranquilo y alegre."));
        store.put(2, new Pokemon(2, "Totodile", "Macho", 125, List.of("Agua"), "Alegre", "pokemon con una mordida potente"));
        store.put(3, new Pokemon(3, "Luxray", "Macho", 170, List.of("Eléctrico"), "Firme", "pokemon electrico con una velocidad alta"));
    }

    @Override
    public List<Pokemon> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Pokemon> findById(Integer id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Pokemon create(PokemonRequest request) {
        Pokemon pokemon = toEntity(request);
        store.put(pokemon.getId(), pokemon);
        return pokemon;
    }

    @Override
    public Pokemon update(Integer id, PokemonRequest request) {
        request.setId(id);
        Pokemon pokemon = toEntity(request);
        store.put(id, pokemon);
        return pokemon;
    }

    @Override
    public void delete(Integer id) {
        store.remove(id);
    }

    private Pokemon toEntity(PokemonRequest r) {
        return new Pokemon(
                r.getId(),
                r.getNombre(),
                r.getSexo(),
                r.getHp(),
                r.getTipo(),
                r.getNaturaleza(),
                r.getDescripcion()
        );
    }
}
