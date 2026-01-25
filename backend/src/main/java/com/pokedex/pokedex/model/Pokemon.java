package com.pokedex.pokedex.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

/**
 * Entidad MongoDB: representa un Pokémon.
 *
 * Coincide con la estructura vista en MongoDB Atlas:
 *  - _id (número)
 *  - nombre (String)
 *  - sexo (String)
 *  - hp (int)
 *  - tipo (Array<String>)
 *  - naturaleza (String)
 *  - descripcion (String)
 *
 * Nota: en MongoDB Atlas vuestra colección se llama "Pokemons".
 */
@Document(collection = "Pokemons")
public class Pokemon {

    @Id
    private Integer id;

    private String nombre;
    private String sexo;
    private int hp;
    private List<String> tipo;
    private String naturaleza;
    private String descripcion;

    public Pokemon() {
    }

    public Pokemon(Integer id, String nombre, String sexo, int hp, List<String> tipo, String naturaleza, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.sexo = sexo;
        this.hp = hp;
        this.tipo = tipo;
        this.naturaleza = naturaleza;
        this.descripcion = descripcion;
    }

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
