package com.api.tp3.strategies;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.api.tp3.models.Cancion;

public class RecomendacionPorPopularidad implements EstrategiaRecomendacion {
    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                .sorted(Comparator.comparingInt((Cancion c) -> c.getReproducciones().get()).reversed())
                .limit(5)
                .collect(Collectors.toList());
    }
}
