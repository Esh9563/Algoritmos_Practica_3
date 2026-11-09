package com.example.practica_3.GUI;

import com.example.practica_3.DiceGame.DiceGame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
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

        Scene scene = new Scene(root, 1200, 700);

        stage.setTitle("The Dice Game - Practica #3");
        stage.setScene(scene);
        stage.show();
    }
}