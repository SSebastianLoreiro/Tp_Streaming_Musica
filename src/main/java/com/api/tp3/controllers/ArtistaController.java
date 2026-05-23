package com.api.tp3.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.tp3.services.ArtistaService;
import java.util.List;
import com.api.tp3.models.*;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    @GetMapping
    public ResponseEntity<List<Artista>> mostrarArtistas() {
        return ResponseEntity.ok(artistaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artista> buscarPorId(@PathVariable String id) {
        return artistaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Artista>> buscar(
            @RequestParam String nombre) {
        return ResponseEntity.ok(artistaService.buscar(nombre));
    }
}
