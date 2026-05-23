package com.api.tp3.repositories;

import org.springframework.stereotype.Repository;
import java.util.*;
import com.api.tp3.models.Productora;

@Repository
public class ProductoraRepository {
    private List<Productora> listaDeProductoras = new ArrayList<>();

    public Productora save(Productora productora) {
        listaDeProductoras.add(productora);
        return productora;
    }

    public List<Productora> findAll() {
        return this.listaDeProductoras;
    }

    public Optional<Productora> findById(String id) {
        return listaDeProductoras.stream()
                .filter(productora -> productora.getId().equals(id))
                .findFirst();
    }
}
