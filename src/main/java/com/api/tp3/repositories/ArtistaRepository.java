package com.api.tp3.repositories;

import com.api.tp3.models.*;
import java.util.*;
import org.springframework.stereotype.Repository;

@Repository
public class ArtistaRepository {
    private List<Artista> listaDeArtistas = new ArrayList<>();

    public Artista save(Artista artista) {
        listaDeArtistas.add(artista);
        return artista;
    }

    public List<Artista> findAll() {
        return listaDeArtistas;
    }

    public Optional<Artista> findById(String id) {
        return listaDeArtistas.stream()
                .filter(artista -> artista.getId().equals(id))
                .findFirst();
    }
}
