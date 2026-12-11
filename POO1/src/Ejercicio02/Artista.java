package org.example.Ejercicio02.Ejercicio02;

public class Artista {
    String nombre;
    EnumOrigen origen;
    Boolean activo;
    Album[] albums;

    public Artista(String nombre, EnumOrigen origen, Boolean activo, Album albums){
        this.nombre=nombre;
        this.origen=origen;
        this.activo=activo;
        this.albums= new Album[]{albums};
    }

    public Artista() {

    }
}
