package com.example.batallanavalproyectomn.factory;

import com.example.batallanavalproyectomn.model.Barco;
import com.example.batallanavalproyectomn.model.TipoBarco;

public class BarcoFactory {

    public static Barco crearBarco(TipoBarco tipo) {
        return new Barco(tipo);
    }

}