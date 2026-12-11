package org.example.Ejercicio02.Ejercicio04;

public class Socio {
    int numCarnet;
    String nombre;
    String correo;
    boolean sancion;

    public Socio(int numCarnet, String nombre, String correo, boolean sancion) {
        this.numCarnet = numCarnet;
        this.nombre = nombre;
        this.correo = correo;
        this.sancion = sancion;
    }

    public void mostrarSocio(){
        System.out.print(numCarnet+"\n"+nombre+"\n"+correo+"\n"+sancion);
    }
}
