package com.example.practica_3.DiceGame;

public class Cliente
{
    private int id;
    private int turnoEntrada;
    private int turnoSalida;

    public Cliente(int id, int turnoEntrada)
    {
        this.id = id;
        this.turnoEntrada = turnoEntrada;
        this.turnoSalida = -1;
    }

    public int getId()
    {
        return id;
    }

    public int getTurnoEntrada()
    {
        return turnoEntrada;
    }

    public int getTurnoSalida()
    {
        return turnoSalida;
    }

    public void setTurnoSalida(int turnoSalida)
    {
        this.turnoSalida = turnoSalida;
    }

    public int getTiempoEnSistema()
    {
        if (turnoSalida == -1)
        {
            return -1;
        }

        return turnoSalida - turnoEntrada;
    }
}
