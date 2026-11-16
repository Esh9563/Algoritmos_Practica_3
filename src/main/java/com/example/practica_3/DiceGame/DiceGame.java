package com.example.practica_3.DiceGame;

public class DiceGame
{
    private Estacion[] estaciones;
    private Estadisticas estadisticas;
    private int turno;
    private int turnosMaximos;
    private int clientesTerminados;
    private int siguienteId;

    public DiceGame()
    {
        turno = 0;
        turnosMaximos = 20;
        clientesTerminados = 0;
        siguienteId = 1;
        estadisticas = new Estadisticas();

        estaciones = new Estacion[10];

        for (int i = 0; i < estaciones.length; i++)
        {
            estaciones[i] = new Estacion(i + 1, 100);
        }

        crearClientesIniciales();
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

    public void tirarDados()
    {
        for (Estacion estacion : estaciones)
        {
            estacion.tirarDado();
        }
    }

    public void mover()
    {
        int terminadosEnTurno = 0;

        for (int i = estaciones.length - 1; i >= 0; i--)
        {
            Estacion actual = estaciones[i];

            int capacidad = actual.getValorDado();
            int movidos = 0;

            for (int j = 0; j < capacidad; j++)
            {
                Cliente cliente;

                if (i == 0)
                {
                    // Entra un cliente nuevo
                    cliente = new Cliente(siguienteId, turno);
                    siguienteId++;
                }
                else
                {
                    cliente = actual.moverCliente();

                    if (cliente == null)
                    {
                        break;
                    }
                }

                // Última estación
                if (i == estaciones.length - 1)
                {
                    cliente.setTurnoSalida(turno + 1);
                    clientesTerminados++;
                    terminadosEnTurno++;
                    estadisticas.agregarTiempoEnSistema(cliente.getTiempoEnSistema());
                }
                else
                {
                    estaciones[i + 1].recibirCliente(cliente);
                }

                movidos++;
            }

            actual.registrarMovidos(movidos);
        }

        turno++;

        estadisticas.agregarThroughput(terminadosEnTurno);
        estadisticas.agregarNumeroEnSistema(getNumeroEnSistema());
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

    public void moverDado(int origen, int indiceDado, int destino)
    {
        Dado dado = estaciones[origen].quitarDado(indiceDado);
        estaciones[destino].agregarDado(dado);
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

    public Estadisticas getEstadisticas()
    {
        return estadisticas;
    }

    public boolean juegoTerminado()
    {
        return turno >= turnosMaximos;
    }
}