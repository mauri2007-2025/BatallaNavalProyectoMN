package com.example.batallanavalproyectomn.model;

public class ResultadoAtaque {

    private ResultadoDisparo resultado;
    private Barco barco;

    public ResultadoAtaque(ResultadoDisparo resultado, Barco barco) {

        this.resultado = resultado;
        this.barco = barco;

    }

    public ResultadoDisparo getResultado() {
        return resultado;
    }

    public Barco getBarco() {
        return barco;
    }

}