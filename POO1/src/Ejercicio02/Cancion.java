package org.example.Ejercicio02.Ejercicio02;

public class Cancion {

    String titulo;
    int segundos;
    int reproducciones;
    Album album;

    public Cancion(Album album, int reproducciones, int segundos, String titulo) {
        this.album = album;
        this.reproducciones = reproducciones;
        this.segundos = segundos;
        this.titulo = titulo;
    }

    public Cancion() {

    }
}
