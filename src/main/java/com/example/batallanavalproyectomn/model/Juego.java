package com.example.batallanavalproyectomn.model;
import java.io.Serializable;
import com.example.batallanavalproyectomn.factory.BarcoFactory;

public class Juego implements Serializable {

    private JugadorHumano jugador;
    private Maquina maquina;

    private boolean turnoJugador;

    public Juego(String nombreJugador) {

        jugador = new JugadorHumano(nombreJugador);
        maquina = new Maquina();

        turnoJugador = true;

    }

    public JugadorHumano getJugador() {
        return jugador;
    }

    public Maquina getMaquina() {
        return maquina;
    }

    public boolean isTurnoJugador() {
        return turnoJugador;
    }

    public void cambiarTurno() {
        turnoJugador = !turnoJugador;
    }

    public void colocarBarcosMaquina() {

        colocarBarcosAleatorios(maquina.getTablero());

    }

    private void colocarBarcosAleatorios(Tablero tablero) {

        colocarBarco(tablero, TipoBarco.PORTAAVIONES);

        colocarBarco(tablero, TipoBarco.SUBMARINO);
        colocarBarco(tablero, TipoBarco.SUBMARINO);

        colocarBarco(tablero, TipoBarco.DESTRUCTOR);
        colocarBarco(tablero, TipoBarco.DESTRUCTOR);
        colocarBarco(tablero, TipoBarco.DESTRUCTOR);

        colocarBarco(tablero, TipoBarco.FRAGATA);
        colocarBarco(tablero, TipoBarco.FRAGATA);
        colocarBarco(tablero, TipoBarco.FRAGATA);
        colocarBarco(tablero, TipoBarco.FRAGATA);

    }

    private void colocarBarco(Tablero tablero, TipoBarco tipo) {

        boolean colocado = false;

        while (!colocado) {

            int fila = Util.numeroAleatorio(0, 9);

            int columna = Util.numeroAleatorio(0, 9);

            Orientacion orientacion = Util.orientacionAleatoria();

            Barco barco = BarcoFactory.crearBarco(tipo);

            colocado = tablero.colocarBarco(
                    barco,
                    fila,
                    columna,
                    orientacion
            );

        }

    }

    public ResultadoAtaque dispararMaquina(int fila, int columna) {

        Casilla casilla = maquina.getTablero().getCasilla(fila, columna);

        if (casilla.isDisparada()) {
            return new ResultadoAtaque(ResultadoDisparo.REPETIDO, null);
        }

        casilla.setDisparada(true);

        if (!casilla.tieneBarco()) {
            return new ResultadoAtaque(ResultadoDisparo.AGUA, null);
        }

        Barco barco = casilla.getBarco();

        barco.recibirImpacto();

        if (barco.estaHundido()) {

            jugador.aumentarBarcosHundidos();

            if (jugador.getBarcosHundidos() ==
                    maquina.getTablero().getBarcos().size()) {

                return new ResultadoAtaque(ResultadoDisparo.VICTORIA, barco);

            }

            return new ResultadoAtaque(ResultadoDisparo.HUNDIDO, barco);

        }

        return new ResultadoAtaque(ResultadoDisparo.TOCADO, barco);

    }

    public ResultadoAtaque dispararJugador(int fila, int columna) {

        Casilla casilla = jugador.getTablero().getCasilla(fila, columna);

        if (casilla.isDisparada()) {
            return new ResultadoAtaque(ResultadoDisparo.REPETIDO, null);
        }

        casilla.setDisparada(true);

        if (!casilla.tieneBarco()) {
            return new ResultadoAtaque(ResultadoDisparo.AGUA, null);
        }

        Barco barco = casilla.getBarco();

        barco.recibirImpacto();

        if (barco.estaHundido()) {

            maquina.aumentarBarcosHundidos();

            if (maquina.getBarcosHundidos()
                    == jugador.getTablero().getBarcos().size()) {

                return new ResultadoAtaque(ResultadoDisparo.VICTORIA, barco);

            }

            return new ResultadoAtaque(ResultadoDisparo.HUNDIDO, barco);

        }

        return new ResultadoAtaque(ResultadoDisparo.TOCADO, barco);

    }
}