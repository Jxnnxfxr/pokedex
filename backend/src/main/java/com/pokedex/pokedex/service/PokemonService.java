package com.pokedex.pokedex.service;

import com.pokedex.pokedex.dto.PokemonRequest;
import com.pokedex.pokedex.model.Pokemon;

import java.util.List;
import java.util.Optional;

/**
 * Capa de servicio: aquí vive la lógica.
 *
 * En un backend real, el Controller NO debería hablar directamente con el repositorio.
 * Este diseño ayuda a:
 * - separar responsabilidades
 * - testear la lógica
 * - cambiar la base de datos sin tocar el Controller
 */
public interface PokemonService {

    List<Pokemon> findAll();

    Optional<Pokemon> findById(Integer id);

    Pokemon create(PokemonRequest request);

    Pokemon update(Integer id, PokemonRequest request);

    void delete(Integer id);
}
