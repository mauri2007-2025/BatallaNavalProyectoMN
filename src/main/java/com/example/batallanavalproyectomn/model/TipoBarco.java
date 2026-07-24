package com.example.batallanavalproyectomn.model;

public enum TipoBarco {

    PORTAAVIONES(4),
    SUBMARINO(3),
    DESTRUCTOR(2),
    FRAGATA(1);

    private final int tamanio;

    TipoBarco(int tamanio) {
        this.tamanio = tamanio;
    }

    public int getTamanio() {
        return tamanio;
    }

}