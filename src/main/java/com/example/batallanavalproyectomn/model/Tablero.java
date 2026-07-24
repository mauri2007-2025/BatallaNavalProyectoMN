package com.example.batallanavalproyectomn.model;

import com.example.batallanavalproyectomn.controller.HelloController;
import com.example.batallanavalproyectomn.exception.BarcoInvalidoException;

import java.util.ArrayList;
import java.io.Serializable;

public class Tablero implements Serializable {

    public static final int TAMANIO = 10;

    private Casilla[][] casillas;
    private ArrayList<Barco> barcos;

    public Tablero() {

        casillas = new Casilla[TAMANIO][TAMANIO];
        barcos = new ArrayList<>();

        inicializarCasillas();

    }

    /**
     * Crea las 100 casillas del tablero.
     */
    private void inicializarCasillas() {

        for (int fila = 0; fila < TAMANIO; fila++) {

            for (int columna = 0; columna < TAMANIO; columna++) {

                casillas[fila][columna] = new Casilla(fila, columna);

            }

        }

    }

    /**
     * Verifica si un barco puede colocarse en la posición indicada.
     */
    public boolean puedeColocarBarco(Barco barco,
                                     int fila,
                                     int columna,
                                     Orientacion orientacion) {

        if (fila < 0 || fila >= TAMANIO || columna < 0 || columna >= TAMANIO) {
            return false;
        }

        if (orientacion == Orientacion.HORIZONTAL) {

            if (columna + barco.getTamanio() > TAMANIO) {
                return false;
            }

            for (int i = 0; i < barco.getTamanio(); i++) {

                if (casillas[fila][columna + i].tieneBarco()) {
                    return false;
                }

            }

        } else {

            if (fila + barco.getTamanio() > TAMANIO) {
                return false;
            }

            for (int i = 0; i < barco.getTamanio(); i++) {

                if (casillas[fila + i][columna].tieneBarco()) {
                    return false;
                }

            }

        }

        return true;

    }

    /**
     * Coloca un barco en el tablero.
     */
    public boolean colocarBarco(Barco barco,
                                int fila,
                                int columna,
                                Orientacion orientacion) {

        if (!puedeColocarBarco(barco, fila, columna, orientacion)) {
            return false;
        }

        barco.setFila(fila);
        barco.setColumna(columna);
        barco.setOrientacion(orientacion);

        if (orientacion == Orientacion.HORIZONTAL) {

            for (int i = 0; i < barco.getTamanio(); i++) {

                Casilla casilla = casillas[fila][columna+i];

                casilla.setBarco(barco);

                barco.agregarCasilla(casilla);

            }

        } else {

            for (int i = 0; i < barco.getTamanio(); i++) {

                Casilla casilla = casillas[fila+i][columna];

                casilla.setBarco(barco);

                barco.agregarCasilla(casilla);

            }

        }

        barcos.add(barco);

        return true;

    }

    public void colocarBarcoSeguro(Barco barco,
                                   int fila,
                                   int columna,
                                   Orientacion orientacion)
            throws BarcoInvalidoException {

        if (!colocarBarco(barco, fila, columna, orientacion)) {

            throw new BarcoInvalidoException(
                    "No es posible colocar el barco en esa posición.");

        }

    }

    /**
     * Devuelve la casilla indicada.
     */
    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    /**
     * Devuelve todas las casillas.
     */
    public Casilla[][] getCasillas() {
        return casillas;
    }

    /**
     * Devuelve la lista de barcos.
     */
    public ArrayList<Barco> getBarcos() {
        return barcos;
    }

    /**
     * Elimina todos los barcos del tablero.
     */
    public void limpiarTablero() {

        barcos.clear();

        for (int fila = 0; fila < TAMANIO; fila++) {

            for (int columna = 0; columna < TAMANIO; columna++) {

                casillas[fila][columna].setBarco(null);
                casillas[fila][columna].setDisparada(false);

            }

        }

    }

}