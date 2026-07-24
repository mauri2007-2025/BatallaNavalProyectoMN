package com.example.batallanavalproyectomn.model.strategy;

import com.example.batallanavalproyectomn.model.*;

        import java.util.Random;

public class EstrategiaAleatoria implements EstrategiaDisparo {

    private Random random = new Random();

    @Override
    public Casilla obtenerObjetivo(Jugador jugador) {

        Casilla casilla;

        do {

            int fila = random.nextInt(Tablero.TAMANIO);
            int columna = random.nextInt(Tablero.TAMANIO);

            casilla = jugador.getTablero().getCasilla(fila, columna);

        } while (casilla.isDisparada());

        return casilla;

    }

}