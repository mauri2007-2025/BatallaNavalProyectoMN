package com.example.batallanavalproyectomn.model;

import java.util.Random;

public class Util {

    private static final Random random = new Random();

    public static int numeroAleatorio(int minimo, int maximo){

        return random.nextInt(maximo - minimo + 1) + minimo;

    }

    public static Orientacion orientacionAleatoria(){

        if(random.nextBoolean()){

            return Orientacion.HORIZONTAL;

        }

        return Orientacion.VERTICAL;

    }

}