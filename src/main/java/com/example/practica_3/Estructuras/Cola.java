package com.example.practica_3.Estructuras;

public class Cola <T>
{
    private T[] cola;
    private int fin;
    private int inicio;
    private int cantidad;

    public Cola()
    {
        cola = (T[]) new Object[10];
        fin = -1;
        inicio = -1;
        cantidad = 0;
    }

    public Cola(int longitud)
    {
        cola = (T[]) new Object[longitud];
        fin = -1;
        inicio = -1;
        cantidad = 0;
    }

    public void insertarDato(T dato)
    {
        if (fin == cola.length - 1)
        {
            System.out.println("Desbordamiento");
        }
        else
        {
            fin++;
            cola[fin] = dato;
            cantidad++;

            if (inicio == -1)
            {
                inicio = 0;
            }
        }
    }

    public T eliminarDato()
    {
        if (inicio != -1)
        {
            T dato = cola[inicio];
            cola[inicio] = null;

            if (inicio == fin)
            {
                inicio = -1;
                fin = -1;
            }
            else
            {
                inicio++;
            }
            cantidad--;
            return dato;
        }
        else
        {
            System.out.println("Subdesbordamiento");
            return null;
        }
    }

    public boolean vacia()
    {
        return inicio == -1;
    }

    public boolean llena()
    {
        return fin == cola.length - 1;
    }

    public int cantidadDatos()
    {
        return cantidad;
    }
}
