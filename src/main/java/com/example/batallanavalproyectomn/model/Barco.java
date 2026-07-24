package com.example.batallanavalproyectomn.model;
import java.util.ArrayList;
import java.io.Serializable;


public class Barco implements Serializable {
    private ArrayList<Casilla> casillas;
    private TipoBarco tipo;
    private Orientacion orientacion;

    private int fila;
    private int columna;

    private int impactos;




    public Barco(TipoBarco tipo) {
        casillas = new ArrayList<>();
        this.tipo = tipo;
        orientacion = Orientacion.HORIZONTAL;

        fila = -1;
        columna = -1;

        impactos = 0;

    }

    public void agregarCasilla(Casilla casilla){

        casillas.add(casilla);

    }

    public ArrayList<Casilla> getCasillas(){

        return casillas;

    }

    public TipoBarco getTipo() {
        return tipo;
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    public void setOrientacion(Orientacion orientacion) {
        this.orientacion = orientacion;
    }

    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public int getTamanio() {
        return tipo.getTamanio();
    }

    public void recibirImpacto() {
        impactos++;
    }

    public boolean estaHundido() {
        return impactos == getTamanio();
    }

    public int getImpactos() {
        return impactos;
    }

}