package com.example.batallanavalproyectomn.strategy;

import com.example.batallanavalproyectomn.model.Casilla;

import java.util.Queue;
import java.util.Random;

public class EstrategiaBasica implements EstrategiaDisparo {

    private final Queue<Casilla> objetivos;
    private final Casilla[][] casillas;
    private final Random random;

    public EstrategiaBasica(Queue<Casilla> objetivos,
                            Casilla[][] casillas,
                            Random random) {

        this.objetivos = objetivos;
        this.casillas = casillas;
        this.random = random;

    }

    @Override
    public Casilla obtenerObjetivo() {

        if (!objetivos.isEmpty()) {

            return objetivos.poll();

        }

        int fila = random.nextInt(10);
        int columna = random.nextInt(10);

        return casillas[fila][columna];

    }

}