package com.api.tp3.services;

import com.api.tp3.repositories.AlbumRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

import com.api.tp3.models.Album;

@Service
public class AlbumService {
    private final AlbumRepository repositorioDeAlbumes;

    public AlbumService(AlbumRepository repositorioDeAlbumes) {
        this.repositorioDeAlbumes = repositorioDeAlbumes;
    }

    /*
     * findAll
     * Encontrar por id
     * busacar por nombre
     */

    public List<Album> findAll() {
        return repositorioDeAlbumes.findAll();
    }

    public Optional<Album> findById(String id) {
        return repositorioDeAlbumes.findById(id);
    }

    public List<Album> buscar(String nombre) {
        return repositorioDeAlbumes.findAll().stream()
                .filter(album -> nombre == null || album.getTitulo().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }
}
