package com.example.batallanavalproyectomn.model;
import java.io.Serializable;
public abstract class Jugador implements Serializable {

    protected String nombre;
    protected Tablero tablero;
    protected int barcosHundidos;

    public Jugador(String nombre) {

        this.nombre = nombre;
        this.tablero = new Tablero();
        this.barcosHundidos = 0;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public int getBarcosHundidos() {
        return barcosHundidos;
    }

    public void aumentarBarcosHundidos() {
        barcosHundidos++;
    }

}