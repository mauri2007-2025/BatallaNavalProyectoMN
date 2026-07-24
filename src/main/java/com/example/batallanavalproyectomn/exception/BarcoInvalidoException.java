package com.example.batallanavalproyectomn.exception;

/**
 * Excepción lanzada cuando se intenta colocar un barco en una posición no válida del tablero.
 */
public class BarcoInvalidoException extends Exception {

    /**
     * Crea una nueva excepción con el mensaje indicado.
     *
     * @param mensaje descripción del error.
     */
    public BarcoInvalidoException(String mensaje) {
        super(mensaje);
    }

}