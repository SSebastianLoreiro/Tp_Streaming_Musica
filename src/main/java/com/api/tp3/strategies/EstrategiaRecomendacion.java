package com.api.tp3.strategies;

import java.util.List;

import com.api.tp3.models.Cancion;

public interface EstrategiaRecomendacion {
    List<Cancion> recomendar(List<Cancion> catalogo, Cancion base);

}
