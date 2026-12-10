import Ejercicio02.Album;
import Ejercicio02.Artista;
import Ejercicio02.Cancion;
import Ejercicio02.EnumOrigen;

void main() {
    Cancion cancion1=new Cancion(new Album(), 357, 200, "Hola");
    Artista artista1=new Artista("Federico", EnumOrigen.ESPAÑA, true, new Album());
    Album album1=new Album("musikita wapa", "10/02/2005", "sdsadgjagasgjk", new Artista(), new Cancion[]);



    album1.mostrarAlbum();
}
