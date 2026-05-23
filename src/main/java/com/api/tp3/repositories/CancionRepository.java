package com.api.tp3.repositories;

import com.api.tp3.models.*;
import java.util.*;
import org.springframework.stereotype.Repository;

@Repository
public class CancionRepository {
    private List<Cancion> listaDeCanciones = new ArrayList<>();

    public Cancion save(Cancion cancion) {
        listaDeCanciones.add(cancion);
        return cancion;
    }

    public List<Cancion> findAll() {
        return listaDeCanciones;
    }

    public Optional<Cancion> findById(String id) {
        return listaDeCanciones.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
}
