package com.example.practica_3.DiceGame;

import com.example.practica_3.Estructuras.Cola;

import java.util.ArrayList;

public class Estacion
{
    private int numero; //numero de estacion (1 al 10)
    private Cola<Cliente> cola;
    private Dado dado;
    private ArrayList<Dado> dados;
    private int cantidadMovida; // clientes que movió en el último turno
    private int totalMovido; // clientes que ha movido en todo el juego

    public Estacion(int numero, int capacidadCola)
    {
        this.numero = numero;
        this.cola = new Cola<>(capacidadCola);
        this.dado = new Dado();
        this.dados = new ArrayList<>();
        this.dados.add(dado);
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
        int suma = 0;

        for (Dado dado : dados)
        {
            suma += dado.getValor();
        }

        return suma;
    }

    public int getCantidadClientes()
    {
        return cola.cantidadDatos();
    }

    public int getCantidadMovida()
    {
        return cantidadMovida;
    }

    public int getTotalMovido()
    {
        return totalMovido;
    }

    public void registrarMovidos(int movidos)
    {
        this.cantidadMovida = movidos;
        this.totalMovido += movidos;
    }

    public void tirarDado()
    {
        for (Dado dado : dados)
        {
            dado.tirar();
        }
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

    public void agregarDado(Dado dado)
    {
        dados.add(dado);
    }

    public Dado quitarDado(int indice)
    {
        return dados.remove(indice);
    }

    public int getCantidadDados()
    {
        return dados.size();
    }

    public boolean tieneDado()
    {
        return !dados.isEmpty();
    }

    public int getValorDado(int indice)
    {
        return dados.get(indice).getValor();
    }

}
