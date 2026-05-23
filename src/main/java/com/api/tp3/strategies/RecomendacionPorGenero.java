package com.api.tp3.strategies;

import com.api.tp3.models.Cancion;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RecomendacionPorGenero implements EstrategiaRecomendacion {

    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                .filter(cancion -> cancion.getGenero().equals(base.getGenero()))
                .sorted(Comparator.comparingDouble(Cancion::getRating).reversed())
                .collect(Collectors.toList());
    }
}