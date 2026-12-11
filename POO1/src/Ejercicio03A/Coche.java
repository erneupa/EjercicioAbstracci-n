package org.example.Ejercicio02.Ejercicio03A;

public class Coche {
    String matricula;
    String marca;
    String modelo;
    int kilometraje;
    EnumCombustible combustible;
    Boolean golpe;
    int nivelAceite;

    public Coche(String matricula, String marca, String modelo, int kilometraje, EnumCombustible combustible, Boolean golpe, int nivelAceite) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
        this.combustible = combustible;
        this.golpe = golpe;
        this.nivelAceite = nivelAceite;
    }

    public void mostrarCoche(){
        System.out.print(matricula+"\n"+marca+"\n"+modelo+"\n"+kilometraje+"\n"+combustible+"\n"+golpe+"\n"+nivelAceite);
    }


}
