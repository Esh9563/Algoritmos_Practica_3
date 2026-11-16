package com.example.practica_3.GUI;

import com.example.practica_3.DiceGame.Estacion;
import com.example.practica_3.DiceGame.DiceGame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Optional;

public class VistaDiceGame extends Application
{
    private DiceGame juego;

    private VBox contenedorEstaciones;

    private Label lblTurno;
    private Label lblSistema;
    private Label lblThroughput;
    private Label lblTiempo;

    private Button btnAccion;
    private Button btnReiniciar;

    @Override
    public void start(Stage stage)
    {
        juego = new DiceGame();

        BorderPane root = new BorderPane();

        root.setStyle("-fx-background-color: #f4f4f4;");

        Label titulo = new Label("The Dice Game");

        titulo.setStyle("-fx-font-size: 30px;" + "-fx-font-weight: bold;");

        HBox encabezado = new HBox(titulo);
        encabezado.setAlignment(Pos.CENTER);
        encabezado.setPadding(new Insets(20));
        root.setTop(encabezado);

        contenedorEstaciones = new VBox(25);
        contenedorEstaciones.setAlignment(Pos.CENTER);
        contenedorEstaciones.setPadding(new Insets(20));
        root.setCenter(contenedorEstaciones);

        VBox panelDerecho = crearPanelDerecho();
        root.setRight(panelDerecho);

        iniciar();

        Scene scene = new Scene(root, 1200, 700);

        stage.setTitle("The Dice Game - Practica #3");
        stage.setScene(scene);
        stage.show();
    }

    private void iniciar()
    {
        contenedorEstaciones.getChildren().clear();

        Estacion[] estaciones = juego.getEstaciones();

        HBox fila1 = new HBox(25);
        fila1.setAlignment(Pos.CENTER);

        for (int i = 0; i < 5; i++)
        {
            VBox estacionVisual = crearEstacion(estaciones[i]);
            fila1.getChildren().add(estacionVisual);
        }

        HBox fila2 = new HBox(25);
        fila2.setAlignment(Pos.CENTER);

        for (int i = 5; i < 10; i++)
        {
            VBox estacionVisual = crearEstacion(estaciones[i]);

            fila2.getChildren().add(estacionVisual);
        }

        contenedorEstaciones.getChildren().addAll(fila1, fila2);

        lblTurno.setText(String.valueOf(juego.getTurno()));
        lblSistema.setText(String.valueOf(juego.getNumeroEnSistema()));
        lblThroughput.setText(String.valueOf(juego.getClientesTerminados()));
        lblTiempo.setText(String.format("%.1f", juego.getEstadisticas().promedioTiempoEnSistema()));

        finalizar();
    }

    private VBox crearEstacion(Estacion estacion)
    {
        VBox contenedor = new VBox(8);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setPrefWidth(150);
        contenedor.setPadding(new Insets(10));

        contenedor.setStyle("-fx-background-color: white;" + "-fx-border-color: #cccccc;" + "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;"
        );

        Label numero = new Label("Estación " + estacion.getNumero());
        numero.setStyle("-fx-font-weight: bold;");


        HBox colaVisual = new HBox(4);
        colaVisual.setAlignment(Pos.CENTER);

        int cantidad = estacion.getCantidadClientes();
        int limite = Math.min(cantidad, 10);

        for (int i = 0; i < limite; i++)
        {
            Circle circulo = new Circle(7);
            circulo.setFill(Color.LIGHTGRAY);
            circulo.setStroke(Color.GRAY);
            colaVisual.getChildren().add(circulo);
        }

        // Si hay más de 10
        if (cantidad > 10)
        {
            Label restantes = new Label("+" + (cantidad - 10));
            colaVisual.getChildren().add(restantes);
        }

        Label figura = new Label("👤");
        figura.setStyle("-fx-font-size: 35px;");

        HBox dadosVisuales = new HBox(6);
        dadosVisuales.setAlignment(Pos.CENTER);
        int numeroEstacion = estacion.getNumero() - 1;

        if (!estacion.tieneDado())
        {
            Label sinDado = new Label("Sin dado");

            sinDado.setStyle("-fx-font-size: 15px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #9e9e9e;");

            dadosVisuales.getChildren().add(sinDado);

            contenedor.setStyle("-fx-background-color: #eeeeee;" + "-fx-border-color: #cccccc;" + "-fx-border-radius: 8;" +
                            "-fx-background-radius: 8;");
        }

        for (int i = 0; i < estacion.getCantidadDados(); i++)
        {
            Button dado = new Button("🎲 " + estacion.getValorDado(i));
            dado.setStyle("-fx-font-size: 16px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #c62828;" + "-fx-cursor: hand;");
            int indiceDado = i;
            dado.setOnAction(e -> preguntarDestino(numeroEstacion, indiceDado));
            dadosVisuales.getChildren().add(dado);
        }


        Label esperando = new Label("En espera: " + estacion.getCantidadClientes());
        if (estacion.getNumero() == 1)
        {
            esperando.setText("En espera: ∞");
        }

        Label movidos = new Label("Movidos: " + estacion.getCantidadMovida());


        contenedor.getChildren().addAll(
                numero,
                colaVisual,
                figura,
                dadosVisuales,
                esperando,
                movidos
        );

        return contenedor;
    }

    private VBox crearPanelDerecho()
    {
        VBox panel = new VBox(12);

        panel.setAlignment(Pos.TOP_CENTER);
        panel.setPadding(new Insets(25));
        panel.setPrefWidth(220);
        panel.setStyle("-fx-background-color: white;" + "-fx-border-color: #cccccc;" + "-fx-border-width: 0 0 0 1;");

        Label tituloTurno = new Label("Turnos");
        tituloTurno.setStyle("-fx-font-size: 18px;" + "-fx-font-weight: bold;");
        lblTurno = new Label("0");
        lblTurno.setStyle("-fx-font-size: 28px;");

        Label tituloSistema = new Label("Numeros en el sistema");
        tituloSistema.setStyle("-fx-font-weight: bold;");
        lblSistema = new Label("0");
        lblSistema.setStyle("-fx-font-size: 20px;");

        Label tituloThroughput = new Label("Throughput");
        tituloThroughput.setStyle("-fx-font-weight: bold;");
        lblThroughput = new Label("0");
        lblThroughput.setStyle("-fx-font-size: 20px;");

        Label tituloTiempo = new Label("Tiempo en el sistema");
        tituloTiempo.setStyle("-fx-font-weight: bold;");
        lblTiempo = new Label("0.0");
        lblTiempo.setStyle("-fx-font-size: 20px;");

        Button btnActividad = new Button("Actividad");
        btnActividad.setPrefWidth(150);
        btnActividad.setOnAction(e -> VentanaGraficas.mostrarActividad(juego));

        Button btnThroughput = new Button("Throughput");
        btnThroughput.setPrefWidth(150);
        btnThroughput.setOnAction(e -> VentanaGraficas.mostrarGrafica("Throughput", "Turno",
                "Clientes terminados en el turno", juego.getEstadisticas().getThroughput()));

        Button btnSistema = new Button("Numeros en el sistema");
        btnSistema.setPrefWidth(150);
        btnSistema.setOnAction(e -> VentanaGraficas.mostrarGrafica("Numeros en el sistema",
                "Turno", "Clientes en el sistema", juego.getEstadisticas().getNumeroEnSistema()) );

        Button btnTiempo = new Button("Tiempo en el sistema");
        btnTiempo.setPrefWidth(150);
        btnTiempo.setOnAction(e -> VentanaGraficas.mostrarGrafica("Tiempo en el sistema",
                "Cliente terminado (en orden de salida)", "Turnos en el sistema",
                juego.getEstadisticas().getTiempoEnSistema()));

        btnAccion = new Button("Tirar");
        btnAccion.setPrefWidth(150);
        btnAccion.setPrefHeight(45);
        btnAccion.setStyle("-fx-font-size: 17px;" + "-fx-font-weight: bold;");
        btnAccion.setOnAction(e -> {
            if (btnAccion.getText().equals("Tirar"))
            {

                juego.tirarDados();

                btnAccion.setText("Mover");
            }
            else
            {

                juego.mover();

                btnAccion.setText("Tirar");
            }

            iniciar();
        });

        btnReiniciar = new Button("Reiniciar");
        btnReiniciar.setPrefWidth(150);
        btnReiniciar.setOnAction(e -> {
            juego = new DiceGame();

            btnAccion.setText("Tirar");

            iniciar();
        });

        panel.getChildren().addAll(
                tituloTurno,
                lblTurno,
                new Label("----------------"),
                tituloSistema,
                lblSistema,
                tituloThroughput,
                lblThroughput,
                tituloTiempo,
                lblTiempo,
                new Label("----------------"),
                btnActividad,
                btnThroughput,
                btnSistema,
                btnTiempo,
                new Label("----------------"),
                btnAccion,
                btnReiniciar
        );

        return panel;
    }

    private void preguntarDestino(int origen, int indiceDado)
    {
        ArrayList<String> opciones = new ArrayList<>();

        for (int i = 0; i < 10;  i++)
        {
            if (i != origen)
            {
                opciones.add("Estación " + (i + 1));
            }
        }

        ChoiceDialog<String> dialogo = new ChoiceDialog<>(opciones.get(0), opciones);

        dialogo.setTitle("Mover dado");
        dialogo.setHeaderText("Dado de la estación " + (origen + 1));
        dialogo.setContentText("¿A qué estación lo quieres mover?");

        Optional<String> eleccion = dialogo.showAndWait();

        if (eleccion.isPresent())
        {
            int destino = Integer.parseInt(eleccion.get().replace("Estación ", "")) - 1;

            juego.moverDado(origen, indiceDado, destino);

            iniciar();
        }
    }

    private void finalizar()
    {
        btnAccion.setVisible(!juego.juegoTerminado());
        btnAccion.setManaged(!juego.juegoTerminado());

        if (juego.juegoTerminado())
        {
            btnReiniciar.setPrefWidth(190);
            btnReiniciar.setPrefHeight(75);
            btnReiniciar.setStyle("-fx-font-size: 26px;" + "-fx-font-weight: bold;" + "-fx-base: #c62828;" + "-fx-text-fill: white;");
        }
        else
        {
            btnReiniciar.setPrefWidth(150);
            btnReiniciar.setStyle("");
        }
    }
}