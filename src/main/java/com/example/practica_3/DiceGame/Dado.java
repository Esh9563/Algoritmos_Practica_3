package com.example.practica_3.DiceGame;

import java.util.Random;

public class Dado
{
    private int valor;
    private Random random;

    public Dado()
    {
        random = new Random();
        valor = 1;
    }

    public int tirar()
    {
        valor = random.nextInt(6) + 1;
        return valor;
    }

    public int getValor()
    {
        return valor;
    }
}