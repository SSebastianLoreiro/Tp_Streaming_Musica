package com.api.tp3.models;

import java.util.List;
import java.util.ArrayList;

public class Productora {
    private String id;
    private String nombre;
    private String pais;
    private List<Artista> artistas;
    private List<Album> albums;

    public Productora(String id, String nombre, String pais) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.artistas = new ArrayList<>();
        this.albums = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public List<Artista> getArtistas() {
        return artistas;
    }

    public List<Album> getAlbums() {
        return albums;
    }
}