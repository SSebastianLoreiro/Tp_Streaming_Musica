package com.api.tp3.services;

import com.api.tp3.models.Cancion;
import com.api.tp3.repositories.CancionRepository;
import com.api.tp3.strategies.*;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CancionService {

    private final CancionRepository repositorioDeCanciones;

    public CancionService(CancionRepository repositorioDeCanciones) {
        this.repositorioDeCanciones = repositorioDeCanciones;
    }

    public List<Cancion> findAll() {
        return repositorioDeCanciones.findAll();
    }

    public Optional<Cancion> findById(String id) {
        return repositorioDeCanciones.findById(id);
    }

    public Cancion save(Cancion cancion) {
        return repositorioDeCanciones.save(cancion);
    }

    public int reproducir(String id) {
        return repositorioDeCanciones.findById(id)
                .orElseThrow(() -> new RuntimeException("Canción no encontrada"))
                .getReproducciones()
                .incrementAndGet();
    }

    public List<Cancion> recomendar(String id, String estrategia) {
        Cancion base = repositorioDeCanciones.findById(id)
                .orElseThrow(() -> new RuntimeException("Canción no encontrada"));

        List<Cancion> catalogo = repositorioDeCanciones.findAll();

        EstrategiaRecomendacion estrategiaRecomendacion = switch (estrategia) {
            case "genero" -> new RecomendacionPorGenero();
            case "popularidad" -> new RecomendacionPorPopularidad();
            case "descubrimiento" -> new RecomendacionDescubrimiento();
            default -> throw new RuntimeException("Estrategia no válida");
        };

        return estrategiaRecomendacion.recomendar(catalogo, base);
    }

    public List<Cancion> filtrar(Cancion.Genero genero, String artista, int anioDesde, int anioHasta,
            double ratingMin) {
        return repositorioDeCanciones.findAll().stream()
                .filter(c -> genero == null || c.getGenero().equals(genero))
                .filter(c -> artista == null || c.getArtista().getNombre().equals(artista))
                .filter(c -> c.getFechaLanzamiento().getYear() >= anioDesde)
                .filter(c -> c.getFechaLanzamiento().getYear() <= anioHasta)
                .filter(c -> c.getRating() >= ratingMin)
                .collect(Collectors.toList());
    }

    public List<Cancion> top10() {
        return repositorioDeCanciones.findAll().stream()
                .sorted(Comparator.comparingInt((Cancion c) -> c.getReproducciones().get()).reversed())
                .limit(10)
                .collect(Collectors.toList());
    }

    public Map<Cancion.Genero, Double> promedioDuracionPorGenero() {
        return repositorioDeCanciones.findAll().stream()
                .collect(Collectors.groupingBy(
                        Cancion::getGenero,
                        Collectors.averagingInt(Cancion::getDuracionSegundos)));
    }

    public Optional<Cancion> artistaMasPopular() {
        return repositorioDeCanciones.findAll().stream()
                .collect(Collectors.maxBy(
                        Comparator.comparingInt(c -> c.getReproducciones().get())));
    }

    public Map<Integer, List<Cancion>> distribucionPorDecadas() {
        return repositorioDeCanciones.findAll().stream()
                .collect(Collectors.groupingBy(
                        c -> (c.getFechaLanzamiento().getYear() / 10) * 10));
    }

    public List<Cancion> buscar(String titulo, String artista) {
        return repositorioDeCanciones.findAll().stream()
                .filter(c -> titulo == null || c.getTitulo().equalsIgnoreCase(titulo))
                .filter(c -> artista == null || c.getArtista().getNombre().equalsIgnoreCase(artista))
                .collect(Collectors.toList());
    }

    public List<Cancion> ordenarPorArtistaYFecha() {
        return repositorioDeCanciones.findAll().stream()
                .sorted(Comparator.comparing((Cancion c) -> c.getArtista().getNombre())
                        .thenComparing(Cancion::getFechaLanzamiento)
                        .reversed())
                .collect(Collectors.toList());
    }

    public Optional<Cancion> busquedaBinariPorTitulo(String titulo) {
        List<Cancion> listaOrdenada = repositorioDeCanciones.findAll().stream()
                .sorted(Comparator.comparing(Cancion::getTitulo))
                .collect(Collectors.toList());
        int izquierda = 0;
        int derecha = listaOrdenada.size() - 1;
        while (izquierda <= derecha) {
            int medio = (izquierda + derecha) / 2;
            int comparacion = listaOrdenada.get(medio).getTitulo().compareTo(titulo);

            if (comparacion == 0) {
                // encontraste la canción, devolvés
                return Optional.of(listaOrdenada.get(medio));
            } else if (comparacion < 0) {
                // el título buscado es mayor, movés izquierda al medio + 1
                izquierda = medio + 1;
            } else {
                // el título buscado es menor, movés derecha al medio - 1
                derecha = medio - 1;
            }

        }
        return Optional.empty();
    }

    public List<Cancion> playlistAutomatica(int segundosObjetivo) {
        List<Cancion> catalogo = repositorioDeCanciones.findAll();
        List<Cancion> resultado = new ArrayList<>();
        armarPlaylist(catalogo, 0, segundosObjetivo, resultado);
        return resultado;
    }

    private boolean armarPlaylist(List<Cancion> catalogo, int indice, int segundosRestantes, List<Cancion> resultado) {
        if (segundosRestantes == 0)
            return true;
        if (indice >= catalogo.size() || segundosRestantes < 0)
            return false;

        Cancion cancion = catalogo.get(indice);

        // Incluir la canción
        resultado.add(cancion);
        if (armarPlaylist(catalogo, indice + 1, segundosRestantes - cancion.getDuracionSegundos(), resultado)) {
            return true;
        }

        // No incluir la canción
        resultado.remove(cancion);
        return armarPlaylist(catalogo, indice + 1, segundosRestantes, resultado);
    }
}