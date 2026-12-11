package org.example.Ejercicio02.Ejercicio05;

public class Equipo {
    String nombre;
    String videojuego;
    int jugadores;
    int puntuacion;
    boolean cuotaPagada;

    public Equipo(String nombre, String videojuego, int jugadores, int puntuacion, boolean cuotaPagada) {
        this.nombre = nombre;
        this.videojuego = videojuego;
        this.jugadores = jugadores;
        this.puntuacion = puntuacion;
        this.cuotaPagada = cuotaPagada;
    }

    public void mostrarEquipo(){
        System.out.print(nombre+videojuego+jugadores+puntuacion+cuotaPagada);
    }
}
