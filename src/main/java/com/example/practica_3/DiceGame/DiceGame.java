package com.example.practica_3.DiceGame;

public class DiceGame
{
    private Estacion[] estaciones;
    private int turno;
    private int clientesTerminados;
    private int siguienteId;

    public DiceGame()
    {
        turno = 0;
        clientesTerminados = 0;
        siguienteId = 1;

        estaciones = new Estacion[10];

        for (int i = 0; i < estaciones.length; i++)
        {
            estaciones[i] = new Estacion(i + 1, 100);
        }

    }

    private void crearClientesIniciales() {

        for (int i = 1; i < estaciones.length; i++) {

            for (int j = 0; j < 4; j++) {

                Cliente cliente = new Cliente(siguienteId, 0);

                estaciones[i].recibirCliente(cliente);

                siguienteId++;
            }
        }
    }

    public int getNumeroEnSistema()
    {
        int total = 0;

        for (int i = 0; i < estaciones.length; i++)
        {
            total += estaciones[i].getCantidadClientes();
        }

        return total;
    }

    public Estacion[] getEstaciones()
    {
        return estaciones;
    }

    public int getTurno()
    {
        return turno;
    }

    public int getClientesTerminados()
    {
        return clientesTerminados;
    }
}