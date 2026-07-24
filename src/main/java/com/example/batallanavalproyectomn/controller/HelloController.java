package com.example.batallanavalproyectomn.controller;

import com.example.batallanavalproyectomn.model.*;
import com.example.batallanavalproyectomn.persistence.FileManager;
import com.example.batallanavalproyectomn.exception.BarcoInvalidoException;
import com.example.batallanavalproyectomn.exception.JuegoNoIniciadoException;
import com.example.batallanavalproyectomn.factory.BarcoFactory;
import com.example.batallanavalproyectomn.strategy.EstrategiaBasica;
import com.example.batallanavalproyectomn.strategy.EstrategiaDisparo;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Random;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Optional;
import java.io.IOException;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Line;
import javafx.scene.Group;



public class HelloController implements Initializable {

    @FXML
    private GridPane gridJugador;

    @FXML
    private GridPane gridMaquina;

    @FXML
    private VBox panelFlota;

    @FXML
    private Label lblEstado;

    @FXML
    private TextArea txtEventos;

    @FXML
    private Button btnIniciar;

    @FXML
    private Button btnReiniciar;

    @FXML
    private Button btnMostrarCPU;

    @FXML
    private Button btnRotar;

    //========================
    // MODELO
    //========================

    private Juego juego;
    private FileManager fileManager = new FileManager();

    //========================
    // TABLEROS VISUALES
    //========================

    private Button[][] botonesJugador;

    private Button[][] botonesMaquina;


    //=========================================================
// CONTROL DE LA FLOTA
//=========================================================

    private Barco barcoSeleccionado;
    private Button botonSeleccionado;
    private Orientacion orientacionActual = Orientacion.HORIZONTAL;
    private boolean partidaIniciada = false;
    private Random random = new Random();
    private Queue<Casilla> objetivos = new LinkedList<>();
    private boolean partidaCargada = false;
    private boolean mostrarCPU = false;
    private int barcosColocados = 0;
    private EstrategiaDisparo estrategia;

    //========================
    // INITIALIZE
    //========================

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        fileManager = new FileManager();

        botonesJugador = new Button[10][10];
        botonesMaquina = new Button[10][10];

        crearTableroJugador();
        crearTableroMaquina();

        if (fileManager.existePartida()) {

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

            alert.setTitle("Partida encontrada");
            alert.setHeaderText("Se encontró una partida guardada.");
            alert.setContentText("¿Desea continuarla?");

            Optional<ButtonType> respuesta = alert.showAndWait();

            if (respuesta.isPresent()) {

                if (respuesta.get() == ButtonType.OK) {

                    cargarPartida();

                } else {

                    fileManager.borrarPartida();

                }

            }



        }

        if (!partidaCargada) {

            juego = new Juego("Jugador");
            estrategia = new EstrategiaBasica(
                    objetivos,
                    juego.getJugador().getTablero().getCasillas(),
                    random);

            crearFlota();

            txtEventos.appendText("Bienvenido a Batalla Naval\n");

        }

        estrategia = new EstrategiaBasica(
                objetivos,
                juego.getJugador().getTablero().getCasillas(),
                random);

        actualizarTableroJugador();
        actualizarTableroMaquina();

    }
    //=========================================================
    // TABLERO DEL JUGADOR
    //=========================================================

    private void crearTableroJugador() {

        gridJugador.getChildren().clear();

        for (int fila = 0; fila < 10; fila++) {

            for (int columna = 0; columna < 10; columna++) {

                Button boton = new Button();

                boton.setPrefSize(45,45);

                final int f = fila;
                final int c = columna;

                boton.setOnAction(e -> colocarBarco(f,c));

                botonesJugador[fila][columna]=boton;

                gridJugador.add(boton,columna,fila);

            }

        }

    }

    //=========================================================
    // TABLERO MAQUINA
    //=========================================================

    private void crearTableroMaquina() {

        gridMaquina.getChildren().clear();

        for (int fila = 0; fila < 10; fila++) {

            for (int columna = 0; columna < 10; columna++) {

                Button boton = new Button();

                boton.setPrefSize(45, 45);

                final int f = fila;
                final int c = columna;

                // Cuando el usuario haga clic en una casilla del tablero enemigo
                boton.setOnAction(e -> disparar(f, c));

                botonesMaquina[fila][columna] = boton;

                gridMaquina.add(boton, columna, fila);

            }

        }

    }

    //=========================================================
    // FLOTA
    //=========================================================

    private void crearFlota() {

        panelFlota.getChildren().clear();

        agregarBarco(TipoBarco.PORTAAVIONES);

        agregarBarco(TipoBarco.SUBMARINO);
        agregarBarco(TipoBarco.SUBMARINO);

        agregarBarco(TipoBarco.DESTRUCTOR);
        agregarBarco(TipoBarco.DESTRUCTOR);
        agregarBarco(TipoBarco.DESTRUCTOR);

        agregarBarco(TipoBarco.FRAGATA);
        agregarBarco(TipoBarco.FRAGATA);
        agregarBarco(TipoBarco.FRAGATA);
        agregarBarco(TipoBarco.FRAGATA);

    }

    private void agregarBarco(TipoBarco tipo) {

        Button barco = new Button();

        barco.setPrefHeight(45);
        barco.setPrefWidth(tipo.getTamanio() * 35);

        barco.setText("");

        HBox figuraBarco = new HBox(2);

        for (int i = 0; i < tipo.getTamanio(); i++) {

            Rectangle parte = new Rectangle(20,12);

            parte.setArcWidth(4);
            parte.setArcHeight(4);

            parte.setFill(Color.BLACK);

            figuraBarco.getChildren().add(parte);

        }

        barco.setGraphic(figuraBarco);

        barco.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: black;"
        );

        barco.setFocusTraversable(false);

        Barco nuevoBarco = BarcoFactory.crearBarco(tipo);

        barco.setUserData(nuevoBarco);

        barco.setOnAction(event -> {

            if (botonSeleccionado != null) {

                botonSeleccionado.setStyle(
                        "-fx-background-color: white;" +
                                "-fx-border-color: black;"
                );

            }

            botonSeleccionado = barco;

            barcoSeleccionado = nuevoBarco;

            barco.setStyle(
                    "-fx-background-color: khaki;" +
                            "-fx-border-color: red;" +
                            "-fx-border-width:2;"
            );

            lblEstado.setText(
                    "Barco seleccionado: " + tipo);

        });

        panelFlota.getChildren().add(barco);

    }

    private void colocarBarco(int fila, int columna) {

        if (barcoSeleccionado == null) {

            txtEventos.appendText("Seleccione un barco.\n");
            return;

        }

        try {

            juego.getJugador()
                    .getTablero()
                    .colocarBarcoSeguro(
                            barcoSeleccionado,
                            fila,
                            columna,
                            orientacionActual);

            actualizarTableroJugador();

            panelFlota.getChildren().remove(botonSeleccionado);

            barcoSeleccionado = null;
            botonSeleccionado = null;

            barcosColocados++;

            lblEstado.setText("Barco colocado");

            txtEventos.appendText(
                    "Barcos colocados: "
                            + barcosColocados
                            + "/10\n");

            if (barcosColocados == 10) {

                lblEstado.setText("Todos los barcos colocados.");

                txtEventos.appendText(
                        "Ya puedes iniciar la partida.\n");

            }

        } catch (BarcoInvalidoException e) {

            txtEventos.appendText(e.getMessage() + "\n");

        }

    }

    private void disparar(int fila, int columna) {

        try {

            if (!partidaIniciada) {
                throw new JuegoNoIniciadoException(
                        "Primero debe iniciar la partida.");
            }

        } catch (JuegoNoIniciadoException e) {

            txtEventos.appendText(e.getMessage() + "\n");
            return;

        }

        ResultadoAtaque ataque = juego.dispararMaquina(fila, columna);

        ResultadoDisparo resultado = ataque.getResultado();

        switch (resultado) {

            case AGUA:

                txtEventos.appendText("Agua.\n");

                break;

            case TOCADO:

                txtEventos.appendText("¡Tocado!\n");

                break;

            case REPETIDO:

                txtEventos.appendText("Ya disparó en esa casilla.\n");
                return;

            case HUNDIDO:

                txtEventos.appendText(
                        "¡Has hundido un "
                                + ataque.getBarco().getTipo()
                                + "!\n");

                break;

            case VICTORIA:

                txtEventos.appendText(
                        "¡Has hundido toda la flota enemiga!\n");

                Alert alert = new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Victoria");
                alert.setHeaderText(null);
                alert.setContentText(
                        "¡Felicidades! Has hundido toda la flota enemiga.");

                alert.showAndWait();

                fileManager.borrarPartida();

                partidaIniciada = false;

                break;

        }

        // Redibuja el tablero enemigo con las figuras 2D
        actualizarTableroMaquina();

        // Guarda automáticamente la partida
        guardarAutomaticamente();

        // Si el juego continúa, juega la máquina
        if(!partidaIniciada){
            return;
        }

        if(resultado == ResultadoDisparo.AGUA){
            turnoMaquina();
        }

    }

    private void turnoMaquina() {

        boolean repetirTurno;

        do {

            repetirTurno = false;

            int fila;
            int columna;

            ResultadoAtaque ataque;

            do {

                Casilla objetivo = estrategia.obtenerObjetivo();

                fila = objetivo.getFila();
                columna = objetivo.getColumna();

                ataque = juego.dispararJugador(fila, columna);

            } while (ataque.getResultado() == ResultadoDisparo.REPETIDO);

            switch (ataque.getResultado()) {

                case AGUA:

                    txtEventos.appendText(
                            "La máquina disparó en (" +
                                    fila + ", " +
                                    columna +
                                    ") y cayó al agua.\n");

                    break;

                case TOCADO:

                    txtEventos.appendText(
                            "La máquina impactó uno de tus barcos.\n");

                    agregarVecinos(fila, columna);

                    repetirTurno = true;

                    break;

                case HUNDIDO:

                    txtEventos.appendText(
                            "La máquina hundió un "
                                    + ataque.getBarco().getTipo()
                                    + ".\n");

                    objetivos.clear();

                    repetirTurno = true;

                    break;

                case VICTORIA:

                    txtEventos.appendText(
                            "La máquina hundió tu último barco.\n");

                    objetivos.clear();

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);

                    alert.setTitle("Derrota");
                    alert.setHeaderText(null);
                    alert.setContentText(
                            "La máquina ha ganado la partida.");

                    alert.showAndWait();

                    fileManager.borrarPartida();

                    partidaIniciada = false;

                    repetirTurno = false;

                    break;

                case REPETIDO:

                    break;

            }

            actualizarTableroJugador();

            guardarAutomaticamente();

        } while (partidaIniciada && repetirTurno);

    }

    private void agregarVecinos(int fila, int columna) {

        Tablero tablero = juego.getJugador().getTablero();

        agregarSiEsValida(tablero, fila - 1, columna);
        agregarSiEsValida(tablero, fila + 1, columna);
        agregarSiEsValida(tablero, fila, columna - 1);
        agregarSiEsValida(tablero, fila, columna + 1);

    }

    private boolean estaEnCola(Casilla casilla) {

        for (Casilla objetivo : objetivos) {

            if (objetivo.getFila() == casilla.getFila() &&
                    objetivo.getColumna() == casilla.getColumna()) {

                return true;

            }

        }

        return false;

    }

    private void agregarSiEsValida(Tablero tablero,
                                   int fila,
                                   int columna) {

        if (fila < 0 || fila >= Tablero.TAMANIO) {
            return;
        }

        if (columna < 0 || columna >= Tablero.TAMANIO) {
            return;
        }

        Casilla casilla = tablero.getCasilla(fila, columna);

        if (casilla.isDisparada()) {
            return;
        }

        if (estaEnCola(casilla)) {
            return;
        }

        objetivos.offer(casilla);

    }

    private void guardarAutomaticamente() {

        try {

            fileManager.guardarJuego(juego);

            fileManager.guardarJugador(
                    juego.getJugador());

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

    private void cargarPartida() {

        try {

            juego = fileManager.cargarJuego();
            estrategia = new EstrategiaBasica(
                    objetivos,
                    juego.getJugador().getTablero().getCasillas(),
                    random);

            // Verificar si la partida ya terminó
            boolean jugadorGano =
                    juego.getJugador().getBarcosHundidos() ==
                            juego.getMaquina().getTablero().getBarcos().size();

            boolean maquinaGano =
                    juego.getMaquina().getBarcosHundidos() ==
                            juego.getJugador().getTablero().getBarcos().size();

            if (jugadorGano || maquinaGano) {

                fileManager.borrarPartida();

                juego = new Juego("Jugador");
                estrategia = new EstrategiaBasica(
                        objetivos,
                        juego.getJugador().getTablero().getCasillas(),
                        random);

                partidaCargada = false;
                partidaIniciada = false;

                barcosColocados = 0;

                panelFlota.getChildren().clear();

                crearFlota();

                lblEstado.setText("La partida anterior había finalizado.");

                txtEventos.appendText(
                        "Se inició una nueva partida.\n");

                actualizarTableroJugador();
                actualizarTableroMaquina();

                return;

            }

            partidaCargada = true;
            partidaIniciada = true;

            barcosColocados = juego.getJugador()
                    .getTablero()
                    .getBarcos()
                    .size();

            panelFlota.getChildren().clear();

            lblEstado.setText("Partida restaurada.");

            txtEventos.appendText(
                    "La partida fue cargada correctamente.\n");

            actualizarTableroJugador();
            actualizarTableroMaquina();

        }

        catch (Exception e) {

            e.printStackTrace();

            txtEventos.appendText(
                    "No fue posible cargar la partida.\n");

        }

    }
    private void actualizarTableroJugador() {

        Tablero tablero = juego.getJugador().getTablero();

        for (int fila = 0; fila < 10; fila++) {

            for (int columna = 0; columna < 10; columna++) {

                Casilla casilla = tablero.getCasilla(fila, columna);

                Button boton = botonesJugador[fila][columna];

                boton.setText("");
                boton.setGraphic(null);

                // Color base del tablero
                boton.setStyle("-fx-background-color: lightblue;");

                // Si hay un barco, mostrar el rectángulo gris
                if (casilla.tieneBarco()) {

                    mostrarBarco(boton);

                }

                // Si la casilla fue disparada
                if (casilla.isDisparada()) {

                    if (!casilla.tieneBarco()) {

                        mostrarAgua(boton);

                    }

                    else if (casilla.getBarco().estaHundido()) {

                        mostrarHundido(boton);

                    }

                    else {

                        mostrarTocado(boton);

                    }

                }

            }

        }

    }

    private void actualizarTableroMaquina() {

        Tablero tablero = juego.getMaquina().getTablero();

        for (int fila = 0; fila < 10; fila++) {

            for (int columna = 0; columna < 10; columna++) {

                Casilla casilla = tablero.getCasilla(fila, columna);

                Button boton = botonesMaquina[fila][columna];

                // Limpiar el botón
                boton.setText("");
                boton.setGraphic(null);

                // Fondo del tablero (mar)
                boton.setStyle("-fx-background-color: lightblue;");

                // Mostrar la flota enemiga solo si se activó la opción
                if (mostrarCPU &&
                        casilla.tieneBarco() &&
                        !casilla.isDisparada()) {

                    mostrarBarco(boton);

                }

                // Si todavía no se ha disparado en esta casilla,
                // no hay nada más que dibujar.
                if (!casilla.isDisparada()) {
                    continue;
                }

                // Casilla disparada
                if (!casilla.tieneBarco()) {

                    mostrarAgua(boton);

                }

                else {

                    if (casilla.getBarco().estaHundido()) {

                        mostrarHundido(boton);

                    }

                    else {

                        mostrarTocado(boton);

                    }

                }

            }

        }

    }
    @FXML
    private void iniciarJuego() {

        if(barcosColocados != 10){

            txtEventos.appendText(
                    "Debe colocar los 10 barcos.\n");

            return;

        }

        partidaIniciada = true;

        juego.colocarBarcosMaquina();

        txtEventos.appendText("La máquina ha colocado sus barcos.\n");

        lblEstado.setText("¡Comienza la partida!");

        btnIniciar.setDisable(true);

    }

    @FXML
    private void reiniciarJuego() {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Reiniciar juego");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de reiniciar la partida?");

        Optional<ButtonType> respuesta = alert.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {

            // Borra los archivos guardados
            fileManager.borrarPartida();

            // Crea un juego nuevo
            juego = new Juego("Jugador");
            estrategia = new EstrategiaBasica(
                    objetivos,
                    juego.getJugador().getTablero().getCasillas(),
                    random);

            // Reinicia variables
            partidaIniciada = false;
            partidaCargada = false;
            barcosColocados = 0;
            mostrarCPU = false;

            barcoSeleccionado = null;
            botonSeleccionado = null;

            orientacionActual = Orientacion.HORIZONTAL;

            // Reinicia la IA
            objetivos.clear();

            // Limpia la interfaz
            panelFlota.getChildren().clear();

            txtEventos.clear();
            txtEventos.appendText("Nueva partida iniciada.\n");

            lblEstado.setText("Coloque sus barcos.");

            // Habilita nuevamente los botones
            btnIniciar.setDisable(false);
            btnMostrarCPU.setDisable(false);

            // Vuelve a crear la flota
            crearFlota();

            // Redibuja ambos tableros
            actualizarTableroJugador();
            actualizarTableroMaquina();

        }

    }
    @FXML
    private void mostrarTableroCPU() {

        if (partidaIniciada) {

            txtEventos.appendText(
                    "Esta opción solo está disponible antes de iniciar la partida.\n");

            return;

        }

        mostrarCPU = true;

        actualizarTableroMaquina();

        txtEventos.appendText(
                "Se muestra el tablero de la máquina.\n");

    }
    @FXML
    private void rotarBarco() {

        if(orientacionActual==Orientacion.HORIZONTAL){

            orientacionActual=Orientacion.VERTICAL;

        }

        else{

            orientacionActual=Orientacion.HORIZONTAL;

        }

        lblEstado.setText("Orientación: "+orientacionActual);

    }

    private void mostrarAgua(Button boton) {

        boton.setText("");
        boton.setStyle("-fx-background-color: lightblue;");

        Circle agua = new Circle(6);

        agua.setFill(Color.DODGERBLUE);

        boton.setGraphic(agua);

    }

    private void mostrarBarco(Button boton) {

        boton.setText("");
        boton.setStyle("-fx-background-color: white;");

        Rectangle barco = new Rectangle(28, 14);

        barco.setArcWidth(4);
        barco.setArcHeight(4);

        barco.setFill(Color.BLACK);

        boton.setGraphic(barco);

    }

    private void mostrarTocado(Button boton) {

        boton.setText("");
        boton.setStyle("-fx-background-color: lightblue;");

        Circle impacto = new Circle(7);

        impacto.setFill(Color.GOLD);
        impacto.setStroke(Color.BLACK);

        boton.setGraphic(impacto);

    }

    private void mostrarHundido(Button boton) {

        boton.setText("");
        boton.setStyle("-fx-background-color: lightblue;");

        Rectangle barco = new Rectangle(28, 14);

        barco.setFill(Color.CRIMSON);

        Line linea1 = new Line(0, 0, 28, 14);
        Line linea2 = new Line(0, 14, 28, 0);

        linea1.setStroke(Color.WHITE);
        linea2.setStroke(Color.WHITE);

        Group grupo = new Group(barco, linea1, linea2);

        boton.setGraphic(grupo);

    }


}