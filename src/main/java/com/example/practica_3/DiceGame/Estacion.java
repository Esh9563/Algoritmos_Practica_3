package com.example.practica_3.DiceGame;

import com.example.practica_3.Estructuras.Cola;

public class Estacion
{
    private int numero; //numero de estacion (1 al 10)
    private Cola<Cliente> cola;
    private Dado dado;
    private int cantidadMovida;

    public int getNumero()
    {
        return numero;
    }

    public Cola<Cliente> getCola()
    {
        return cola;
    }

    public int getValorDado()
    {
        return dado.getValor();
    }

    public int getCantidadClientes()
    {
        return cola.cantidadDatos();
    }

    public int getCantidadMovida()
    {
        return cantidadMovida;
    }

}
