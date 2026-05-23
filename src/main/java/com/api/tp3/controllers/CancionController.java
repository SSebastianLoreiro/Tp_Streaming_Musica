package com.api.tp3.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.tp3.services.CancionService;
import java.util.List;
import com.api.tp3.models.*;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {

    private final CancionService cancionService;

    public CancionController(CancionService cancionService) {
        this.cancionService = cancionService;
    }

    @GetMapping
    public ResponseEntity<List<Cancion>> mostrarCanciones() {
        return ResponseEntity.ok(cancionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> buscarPorId(@PathVariable String id) {
        return cancionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cancion>> buscar(
            @RequestParam String titulo,
            @RequestParam String artista) {
        return ResponseEntity.ok(cancionService.buscar(titulo, artista));
    }

    @GetMapping("/{id}/recomendar")
    public ResponseEntity<List<Cancion>> recomendar(
            @PathVariable String id,
            @RequestParam String estrategia) {
        return ResponseEntity.ok(cancionService.recomendar(id, estrategia));
    }

    @GetMapping("/busqueda-binaria")
    public ResponseEntity<Cancion> busquedaBinaria(@RequestParam String titulo) {
        return cancionService.busquedaBinariPorTitulo(titulo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/playlist")
    public ResponseEntity<List<Cancion>> playlist(@RequestParam int segundos) {
        return ResponseEntity.ok(cancionService.playlistAutomatica(segundos));
    }

    @PostMapping("/{id}/reproducir")
    public ResponseEntity<Integer> repodrucir(@PathVariable String id) {
        return ResponseEntity.ok(cancionService.reproducir(id));
    }

}
