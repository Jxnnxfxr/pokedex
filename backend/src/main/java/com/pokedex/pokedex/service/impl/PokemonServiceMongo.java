package com.pokedex.pokedex.service.impl;

import com.pokedex.pokedex.dto.PokemonRequest;
import com.pokedex.pokedex.model.Pokemon;
import com.pokedex.pokedex.repository.PokemonRepository;
import com.pokedex.pokedex.service.PokemonService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación real (MongoDB).
 * Se activa con el perfil 'mongo' (por defecto).
 */
@Service
@Profile("mongo")
public class PokemonServiceMongo implements PokemonService {

    private final PokemonRepository repository;

    public PokemonServiceMongo(PokemonRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Pokemon> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Pokemon> findById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Pokemon create(PokemonRequest request) {
        // Convertimos DTO -> entidad
        Pokemon pokemon = toEntity(request);

        // En Mongo, save() crea si no existe (por id)
        return repository.save(pokemon);
    }

    @Override
    public Pokemon update(Integer id, PokemonRequest request) {
        // En una API real, el id del path manda.
        // Por eso forzamos que el objeto a guardar tenga ese id.
        request.setId(id);

        Pokemon pokemon = toEntity(request);
        return repository.save(pokemon);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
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
