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

    public TipoBarco getTipo() {
        return tipo;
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

}