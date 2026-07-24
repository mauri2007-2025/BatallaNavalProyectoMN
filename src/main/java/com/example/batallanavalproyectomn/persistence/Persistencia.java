package com.example.batallanavalproyectomn.persistence;

import com.example.batallanavalproyectomn.model.Juego;
import com.example.batallanavalproyectomn.model.Jugador;

import java.io.IOException;

public interface Persistencia {

    void guardarJuego(Juego juego) throws Exception;

    Juego cargarJuego() throws Exception;

    void guardarJugador(Jugador jugador)
            throws IOException;

    boolean existePartida();

    boolean existeJugador();

    void borrarPartida();
}