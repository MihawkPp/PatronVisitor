package Productos;

import Visitor.ProductoVisitor;

/**
 * Interface que representa un producto general de nuestro sistema,
 * esta maneja atributos en comun para todos los productos.
 */
public interface Producto {
    /**
     * Metodo principal del Patrón Visitor.
     * 
     * @param visitor El visitante que realizará operaciones sobre el producto.
     */
    void aceptar(ProductoVisitor visitor);

    String getNombre();

    double getPrecio();

    String getCategoria();
}