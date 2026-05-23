package com.api.tp3.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.api.tp3.models.Productora;
import java.util.*;
import com.api.tp3.services.ProductoraService;

@RestController
@RequestMapping("/api/productoras")
public class ProductoraController {
    private final ProductoraService productoraService;

    public ProductoraController(ProductoraService productoraService) {
        this.productoraService = productoraService;
    }

    @GetMapping
    public ResponseEntity<List<Productora>> mostrarProductoras() {
        return ResponseEntity.ok(productoraService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Productora> buscarPorId(@PathVariable String id) {
        return productoraService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Productora>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoraService.buscar(nombre));
    }
}
