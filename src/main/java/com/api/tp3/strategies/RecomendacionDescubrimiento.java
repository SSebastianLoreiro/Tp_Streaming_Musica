package com.api.tp3.strategies;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.api.tp3.models.Cancion;

public class RecomendacionDescubrimiento implements EstrategiaRecomendacion {
    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                .filter(c -> c.getReproducciones().get() < 1000)
                .filter(c -> c.getFechaLanzamiento().isAfter(LocalDate.now().minusYears(2)))
                .filter(c -> !c.getGenero().equals(base.getGenero()))
                .collect(Collectors.toList());
    }
}
