package org.example.Ejercicio02.Ejercicio05;

public class Partida {
    int id;
    String fecha;
    int duracion;
    String ganador;

    public Partida(int id, String fecha, int duracion, String ganador) {
        this.id = id;
        this.fecha = fecha;
        this.duracion = duracion;
        this.ganador = ganador;
    }

    public void mostrarPartida(){
        System.out.print(id+fecha+duracion+ganador);
    }
}
