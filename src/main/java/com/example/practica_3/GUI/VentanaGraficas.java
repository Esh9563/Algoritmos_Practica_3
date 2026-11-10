package com.example.practica_3.GUI;

import com.example.practica_3.DiceGame.Estacion;
import com.example.practica_3.DiceGame.DiceGame;

import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.List;

public class VentanaGraficas
{
    public static void mostrarActividad(DiceGame linea)
    {
        CategoryAxis ejeX = new CategoryAxis();
        ejeX.setLabel("Estación");

        NumberAxis ejeY = new NumberAxis();
        ejeY.setLabel("Clientes movidos por turno (promedio)");

        BarChart<String, Number> grafica = new BarChart<>(ejeX, ejeY);
        grafica.setTitle("Actividad");
        grafica.setLegendVisible(false);

        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        for (Estacion estacion : linea.getEstaciones())
        {
            double promedio = 0;

            if (linea.getTurno() > 0)
            {
                promedio = (double) estacion.getTotalMovido() / linea.getTurno();
            }

            serie.getData().add(new XYChart.Data<>("E" + estacion.getNumero(), promedio));
        }

        grafica.getData().add(serie);


        Stage ventana = new Stage();
        ventana.setTitle("Actividad");
        ventana.setScene(new Scene(new StackPane(grafica), 700, 440));
        ventana.show();
    }

    public static void mostrarGrafica(String titulo, String textoEjeX, String textoEjeY, List<Integer> datos)
    {
        NumberAxis ejeX = new NumberAxis();
        ejeX.setLabel(textoEjeX);

        NumberAxis ejeY = new NumberAxis();
        ejeY.setLabel(textoEjeY);

        LineChart<Number, Number> grafica = new LineChart<>(ejeX, ejeY);
        grafica.setTitle(titulo);
        grafica.setLegendVisible(false);
        grafica.setCreateSymbols(datos.size() <= 40);

        XYChart.Series<Number, Number> serie = new XYChart.Series<>();

        for (int i = 0; i < datos.size(); i++)
        {
            serie.getData().add(new XYChart.Data<>(i + 1, datos.get(i)));
        }

        grafica.getData().add(serie);

        Stage ventana = new Stage();

        ventana.setTitle(titulo);
        ventana.setScene(new Scene(new StackPane(grafica), 700, 440));
        ventana.show();
    }
}
