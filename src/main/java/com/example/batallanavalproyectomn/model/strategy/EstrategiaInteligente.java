package com.example.batallanavalproyectomn.model.strategy;

import com.example.batallanavalproyectomn.model.*;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class EstrategiaInteligente implements EstrategiaDisparo {

    private final Queue<Casilla> objetivos;
    private final Random random;

    public EstrategiaInteligente() {

        objetivos = new LinkedList<>();
        random = new Random();

    }

    @Override
    public Casilla obtenerObjetivo(Jugador jugador) {

        while (!objetivos.isEmpty()) {

            Casilla casilla = objetivos.poll();

            if (!casilla.isDisparada()) {
                return casilla;
            }

        }

        Casilla casilla;

        do {

            int fila = random.nextInt(Tablero.TAMANIO);
            int columna = random.nextInt(Tablero.TAMANIO);

            casilla = jugador.getTablero().getCasilla(fila, columna);

        } while (casilla.isDisparada());

        return casilla;

    }

    public void agregarVecinos(Tablero tablero, Casilla casilla) {

        agregar(tablero, casilla.getFila() - 1, casilla.getColumna());
        agregar(tablero, casilla.getFila() + 1, casilla.getColumna());
        agregar(tablero, casilla.getFila(), casilla.getColumna() - 1);
        agregar(tablero, casilla.getFila(), casilla.getColumna() + 1);

    }

    private void agregar(Tablero tablero, int fila, int columna) {

        if (fila < 0 || fila >= Tablero.TAMANIO) {
            return;
        }

        if (columna < 0 || columna >= Tablero.TAMANIO) {
            return;
        }

        Casilla casilla = tablero.getCasilla(fila, columna);

        if (casilla.isDisparada()) {
            return;
        }

        if (!objetivos.contains(casilla)) {
            objetivos.offer(casilla);
        }

    }

}