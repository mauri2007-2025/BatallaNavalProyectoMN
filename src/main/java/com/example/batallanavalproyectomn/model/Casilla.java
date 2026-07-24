package com.example.batallanavalproyectomn.model;

import java.io.Serializable;

public class Casilla implements Serializable {

    private int fila;
    private int columna;

    private boolean disparada;

    private Barco barco;

    public Casilla(int fila, int columna) {

        this.fila = fila;
        this.columna = columna;
        disparada = false;
        barco = null;

    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDisparada() {
        return disparada;
    }

    public void setDisparada(boolean disparada) {
        this.disparada = disparada;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public boolean tieneBarco() {
        return barco != null;
    }

}