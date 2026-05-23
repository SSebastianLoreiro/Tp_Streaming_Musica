package com.api.tp3.models;

import java.util.List;
import java.util.ArrayList;

public class Artista {
    private String id;
    private String nombre;
    private String nacionalidad;
    private Productora productora;
    private List<Album> discografia;

    public Artista(String id, String nombre, String nacionalidad, Productora productora) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.productora = productora;
        this.discografia = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public Productora getProductora() {
        return productora;
    }

    public List<Album> getDiscografia() {
        return discografia;
    }
}