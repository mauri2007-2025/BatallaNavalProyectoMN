package com.example.batallanavalproyectomn.persistence;

import com.example.batallanavalproyectomn.model.Juego;

public interface Persistencia {

    void guardarJuego(Juego juego) throws Exception;

    Juego cargarJuego() throws Exception;

}