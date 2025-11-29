package Productos;

import Visitor.ProductoVisitor;

/**
 * En esta clase definimos un producto concreto: Libro,
 * Es el modelo para cualquier objeto de tipo Libro del programa.
 */
public class Libro implements Producto {
    private String nombre;
    private double precio;
    private String autor;
    private int numeroPaginas;

    public Libro(String nombre, double precio, String autor, int numeroPaginas) {
        this.nombre = nombre;
        this.precio = precio;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void aceptar(ProductoVisitor visitor) {
        visitor.visitarLibro(this);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return precio;
    }

    @Override
    public String getCategoria() {
        return "Libro";
    }

    public String getAutor() {
        return autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

}
