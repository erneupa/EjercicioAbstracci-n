package org.example.Ejercicio02.Ejercicio04;

public class Libro {
    String isbn;
    String titulo;
    String autor;
    int paginas;
    double precio;
    boolean disponible;

    public Libro(String isbn, String titulo, String autor, int paginas, double precio, boolean disponible) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.precio = precio;
        this.disponible = disponible;
    }

    public void mostrarLibro(){
        System.out.print(isbn+"\n"+titulo+"\n"+autor+"\n"+paginas+"\n"+precio+"\n"+disponible);
    }
}
