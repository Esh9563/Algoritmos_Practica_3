package com.example.practica_3.DiceGame;

import java.util.ArrayList;

public class Estadisticas
{
    private ArrayList<Integer> throughput; // throughput: clientes que terminaron en cada turno.
    private ArrayList<Integer> numeroEnSistema; //numeroEnSistema: clientes dentro del sistema al terminar cada turno.
    private ArrayList<Integer> tiempoEnSistema; //tiempoEnSistema: turnos que pasó en el sistema cada cliente terminado (en orden de salida).

    public Estadisticas()
    {
        throughput = new ArrayList<>();
        numeroEnSistema = new ArrayList<>();
        tiempoEnSistema = new ArrayList<>();
    }

    public void agregarThroughput(int cantidad)
    {
        throughput.add(cantidad);
    }

    public void agregarNumeroEnSistema(int cantidad)
    {
        numeroEnSistema.add(cantidad);
    }

    public void agregarTiempoEnSistema(int turnos)
    {
        tiempoEnSistema.add(turnos);
    }

    public ArrayList<Integer> getThroughput()
    {
        return throughput;
    }

    public ArrayList<Integer> getNumeroEnSistema()
    {
        return numeroEnSistema;
    }

    public ArrayList<Integer> getTiempoEnSistema()
    {
        return tiempoEnSistema;
    }

    /** Promedio de turnos en el sistema de los clientes terminados (0 si aún no hay). */
    public double promedioTiempoEnSistema()
    {
        if (tiempoEnSistema.isEmpty())
        {
            return 0;
        }

        int suma = 0;

        for (int tiempo : tiempoEnSistema)
        {
            suma += tiempo;
        }

        return (double) suma / tiempoEnSistema.size();
    }
}
