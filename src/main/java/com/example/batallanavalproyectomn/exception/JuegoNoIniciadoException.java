package com.example.batallanavalproyectomn.exception;

/**
 * Excepción no marcada lanzada cuando se intenta realizar una acción sin haber iniciado la partida.
 */
public class JuegoNoIniciadoException extends RuntimeException {

    public JuegoNoIniciadoException(String mensaje) {
        super(mensaje);
    }

}