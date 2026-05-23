package com.api.tp3.services;

import com.api.tp3.repositories.ProductoraRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import com.api.tp3.models.Productora;
import java.util.stream.Collectors;

@Service
public class ProductoraService {
    private final ProductoraRepository repositorioDeProductoras;

    public ProductoraService(ProductoraRepository repositorioDeProductoras) {
        this.repositorioDeProductoras = repositorioDeProductoras;
    }

    public List<Productora> findAll() {
        return repositorioDeProductoras.findAll();
    }

    public Optional<Productora> findById(String id) {
        return repositorioDeProductoras.findById(id);
    }

    public List<Productora> buscar(String nombre) {
        return repositorioDeProductoras.findAll().stream()
                .filter(productora -> nombre == null || productora.getNombre().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }
}
