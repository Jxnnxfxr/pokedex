package com.pokedex.pokedex.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * DTO de entrada/salida para el CRUD.
 *
 * ¿Por qué DTO si la entidad ya existe?
 * - Para explicar buenas prácticas en el informe: no exponer directamente entidades de BD
 * - Para validar datos antes de guardar
 */
public class PokemonRequest {

    @NotNull(message = "El id es obligatorio")
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El sexo es obligatorio")
    private String sexo;

    @Min(value = 1, message = "HP debe ser mayor que 0")
    private int hp;

    @NotNull(message = "El tipo es obligatorio")
    private List<String> tipo;

    @NotBlank(message = "La naturaleza es obligatoria")
    private String naturaleza;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public List<String> getTipo() {
        return tipo;
    }

    public void setTipo(List<String> tipo) {
        this.tipo = tipo;
    }

    public String getNaturaleza() {
        return naturaleza;
    }

    public void setNaturaleza(String naturaleza) {
        this.naturaleza = naturaleza;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
