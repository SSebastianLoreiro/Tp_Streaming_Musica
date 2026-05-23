package com.api.tp3.models;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Cancion {
    private String id;
    private String titulo;
    private Artista artista; // objeto, no solo String
    private Album album; // objeto, no solo String
    private Genero genero;
    private int duracionSegundos;
    private AtomicInteger reproducciones;
    private double rating;
    private LocalDate fechaLanzamiento;

    public enum Genero {
        ROCK, POP, JAZZ, ELECTRONICA, CLASICA
    }

    public Cancion(String id, String titulo, Artista artista, Album album,
            Genero genero, int duracionSegundos, double rating, LocalDate fechaLanzamiento) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.genero = genero;
        this.duracionSegundos = duracionSegundos;
        this.reproducciones = new AtomicInteger(0);
        this.rating = rating;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Artista getArtista() {
        return artista;
    }

    public Album getAlbum() {
        return album;
    }

    public Genero getGenero() {
        return genero;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public AtomicInteger getReproducciones() {
        return reproducciones;
    }

    public double getRating() {
        return rating;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }
}