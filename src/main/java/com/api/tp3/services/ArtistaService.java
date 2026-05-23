package com.api.tp3.services;

import com.api.tp3.repositories.ArtistaRepository;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.api.tp3.models.Artista;

@Service
public class ArtistaService {
    private final ArtistaRepository repositorioDeArtistas;

    public ArtistaService(ArtistaRepository repositorioDeArtistas) {
        this.repositorioDeArtistas = repositorioDeArtistas;
    }

    public List<Artista> findAll() {
        return repositorioDeArtistas.findAll();
    }

    /*
     * public Optional<Artista> findById(String id) {
     * return listaDeArtistas.stream()
     * .filter(artista -> artista.getId().equals(id))
     * .findFirst();
     * }
     */

    public Optional<Artista> findById(String id) {
        return repositorioDeArtistas.findById(id);
    }

    public List<Artista> buscar(String nombre) {
        return repositorioDeArtistas.findAll().stream()
                .filter(artista -> nombre == null || artista.getNombre().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }
}
