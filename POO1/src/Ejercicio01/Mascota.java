package Ejercicio01;

public class Mascota {

    String nombre;
    EnumEspecie especie;
    String raza;
    float peso;
    boolean esterilizado;
    String fechaNacimiento;

    public Mascota(String nombre, EnumEspecie especie, String raza, float peso, boolean esterilizado, String fechaNacimiento){
        this.nombre=nombre;
        this.especie=especie;
        this.raza=raza;
        this.peso=peso;
        this.esterilizado=esterilizado;
        this.fechaNacimiento=fechaNacimiento;
    }
    public void FunctionMostrarMascota(){
        System.out.println(nombre+"\n"+especie+"\n"+raza+"\n"+peso+"\n"+esterilizado+"\n"+fechaNacimiento);



    }
}

