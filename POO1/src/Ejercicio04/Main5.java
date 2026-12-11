import org.example.Ejercicio02.Ejercicio04.Libro;
import org.example.Ejercicio02.Ejercicio04.Socio;

void main() {

    Libro libro1=new Libro("234542jk", "Caperucita roja", "autorcito", 1234, 12.93, false);
    Socio socio1=new Socio(2134, "Pedro", "sdaasd@gmail.com", true);

    libro1.mostrarLibro();
    socio1.mostrarSocio();

}
