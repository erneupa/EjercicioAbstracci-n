import org.example.Ejercicio02.Ejercicio05.Equipo;
import org.example.Ejercicio02.Ejercicio05.Partida;

void main() {

    Equipo equipo1=new Equipo("G2A", "CS2", 24, 3, false);
    Partida partida=new Partida(123, "24/10/2026", 167,"G2A" );

    equipo1.mostrarEquipo();
    partida.mostrarPartida();

}
