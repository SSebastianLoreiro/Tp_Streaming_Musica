package com.api.tp3.repositories;

import org.springframework.stereotype.Repository;
import com.api.tp3.models.Album;
import java.util.*;

@Repository
public class AlbumRepository {
    private final List<Album> listaDeAlbumes = new ArrayList<>();

    public Album save(Album album) {
        listaDeAlbumes.add(album);
        return album;
    }

    public List<Album> findAll() {
        return this.listaDeAlbumes;
    }

    public Optional<Album> findById(String id) {
        return listaDeAlbumes.stream()
                .filter(album -> album.getId().equals(id))
                .findFirst();
    }
}
