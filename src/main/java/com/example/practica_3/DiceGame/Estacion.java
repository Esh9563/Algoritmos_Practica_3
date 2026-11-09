package com.example.practica_3.DiceGame;

import com.example.practica_3.Estructuras.Cola;

public class Estacion
{
    private int numero; //numero de estacion (1 al 10)
    private Cola<Cliente> cola;
    private Dado dado;
    private int cantidadMovida;

    public Estacion(int numero, int capacidadCola)
    {
        this.numero = numero;
        this.cola = new Cola<>(capacidadCola);
        this.dado = new Dado();
        this.cantidadMovida = 0;
    }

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

    public void registrarMovidos(int movidos)
    {
        this.cantidadMovida = movidos;
    }

    public void tirarDado()
    {
        dado.tirar();
    }

    public Cliente moverCliente()
    {
        if (cola.vacia())
        {
            return null;
        }

        return cola.eliminarDato();
    }

    public void recibirCliente(Cliente cliente)
    {
        cola.insertarDato(cliente);
    }


}
