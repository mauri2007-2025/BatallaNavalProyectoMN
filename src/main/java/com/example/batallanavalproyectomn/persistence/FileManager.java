package com.example.batallanavalproyectomn.persistence;

import com.example.batallanavalproyectomn.model.Juego;
import com.example.batallanavalproyectomn.model.Jugador;

import java.io.*;

public class FileManager implements Persistencia {

    private static final String ARCHIVO_JUEGO = "partida.dat";
    private static final String ARCHIVO_JUGADOR = "jugador.txt";

    public void guardarJuego(Juego juego) throws IOException {

        ObjectOutputStream salida =
                new ObjectOutputStream(
                        new FileOutputStream(ARCHIVO_JUEGO));

        salida.writeObject(juego);

        salida.close();

    }

    public Juego cargarJuego()
            throws IOException, ClassNotFoundException {

        ObjectInputStream entrada =
                new ObjectInputStream(
                        new FileInputStream(ARCHIVO_JUEGO));

        Juego juego = (Juego) entrada.readObject();

        entrada.close();

        return juego;

    }

    public void guardarJugador(Jugador jugador)
            throws IOException {

        BufferedWriter escritor =
                new BufferedWriter(
                        new FileWriter(ARCHIVO_JUGADOR));

        escritor.write(jugador.getNombre());

        escritor.newLine();

        escritor.write(
                String.valueOf(jugador.getBarcosHundidos()));

        escritor.close();

    }

    public boolean existePartida() {

        return new File(ARCHIVO_JUEGO).exists();

    }

    public boolean existeJugador() {

        return new File(ARCHIVO_JUGADOR).exists();

    }

    public void borrarPartida() {

        File archivoJuego = new File(ARCHIVO_JUEGO);

        if (archivoJuego.exists()) {
            archivoJuego.delete();
        }

        File archivoJugador = new File(ARCHIVO_JUGADOR);

        if (archivoJugador.exists()) {
            archivoJugador.delete();
        }

    }

}