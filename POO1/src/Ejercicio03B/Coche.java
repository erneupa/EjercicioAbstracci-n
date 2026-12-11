package org.example.Ejercicio02.Ejercicio03B;

import org.example.Ejercicio02.Ejercicio03A.EnumCombustible;

import java.util.Arrays;

public class Coche {
    String marca;
    String modelo;
    Double precio;
    String[] color;
    int cv;
    Boolean garantia;

    public Coche(String marca, String modelo, Double precio, String[] color, int cv, Boolean garantia) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.color = color;
        this.cv = cv;
        this.garantia = garantia;
    }

    public void mostrarCoche(){
        System.out.print(marca+"\n"+modelo+"\n"+precio+"\n"+ Arrays.toString(color) +"\n"+cv+"\n"+garantia);
    }


}
