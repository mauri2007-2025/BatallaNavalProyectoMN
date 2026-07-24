package com.example.batallanavalproyectomn.model.strategy;

import com.example.batallanavalproyectomn.model.Casilla;
import com.example.batallanavalproyectomn.model.Jugador;

public interface EstrategiaDisparo {

    Casilla obtenerObjetivo(Jugador jugador);

}