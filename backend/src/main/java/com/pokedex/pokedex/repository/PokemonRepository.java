package com.pokedex.pokedex.repository;

import com.pokedex.pokedex.model.Pokemon;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio MongoDB.
 *
 * Spring Data genera automáticamente las operaciones básicas (CRUD).
 * Al extender MongoRepository<Pokemon, Integer> obtenemos:
 * - findAll()
 * - findById(id)
 * - save(pokemon)
 * - deleteById(id)
 */
@Repository
public interface PokemonRepository extends MongoRepository<Pokemon, Integer> {
}
