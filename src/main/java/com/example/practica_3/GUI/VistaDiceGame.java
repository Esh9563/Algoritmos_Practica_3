package com.example.practica_3.GUI;

import com.example.practica_3.DiceGame.Estacion;
import com.example.practica_3.DiceGame.DiceGame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class VistaDiceGame extends Application
{
    private DiceGame juego;

    private VBox contenedorEstaciones;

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

        Label dado = new Label("🎲 " + estacion.getValorDado());
        dado.setStyle("-fx-font-size: 18px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #c62828;");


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
                dado,
                esperando,
                movidos
        );

        return contenedor;
    }
}