package Visitor;

import Productos.*;

/**
 * Clase visitora que genera etiquetas como una operacion especial sobre los
 * productos.
 */
public class VisitorEtiqueta implements ProductoVisitor {
    public int contador = 0;

    @Override
    public void visitarLibro(Libro libro) {
        System.out.println("Etiqueta #" + ++contador);
        System.out.println("Categoría: " + libro.getCategoria());
        System.out.println("Producto:  " + libro.getNombre());
        System.out.println("Autor:     " + libro.getAutor());
        System.out.println("Páginas:   " + libro.getNumeroPaginas());
        System.out.println("PRECIO:    $" + libro.getPrecio());
    }

    @Override
    public void visitarRopa(Ropa ropa) {
        System.out.println("Etiqueta #" + ++contador);
        System.out.println("Categoría: " + ropa.getCategoria());
        System.out.println("Producto:  " + ropa.getNombre());
        System.out.println("Talla:     " + ropa.getTalla());
        System.out.println("Material:  " + ropa.getMaterial());
        System.out.println("PRECIO:    $" + ropa.getPrecio());
    }

    @Override
    public void visitarElectronica(Electronica electronica) {
        System.out.println("Etiqueta #" + ++contador);
        System.out.println("Categoría: " + electronica.getCategoria());
        System.out.println("Producto:  " + electronica.getNombre());
        System.out.println("Marca:     " + electronica.getMarca());
        System.out.println("Garantía:  " + electronica.getGarantia() + " meses");
        System.out.println("PRECIO:    $" + electronica.getPrecio());
    }
}
