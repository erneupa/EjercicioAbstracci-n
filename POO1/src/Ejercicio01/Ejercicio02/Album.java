package org.example.Ejercicio02.Ejercicio02;

import java.util.Arrays;

public class Album {
    String nombre;
    String anio;
    String urlImagen;
    Artista creador;
    Cancion[] canciones;

    public Album(String nombre, String anio, String urlImagen, Artista creador, Cancion [] canciones){
        this.nombre=nombre;
        this.anio=anio;
        this.urlImagen=urlImagen;
        this.creador=creador;
        this.canciones=canciones;
    }

    public Album() {
        
    }



    public void mostrarAlbum(){
        System.out.println(nombre+"\n"+anio+"\n"+urlImagen+"\n"+creador+"\n"+ Arrays.toString(canciones));
    }
}
