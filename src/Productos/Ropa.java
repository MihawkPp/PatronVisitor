package Productos;

import Visitor.ProductoVisitor;

/**
 * En esta clase definimos un producto concreto: Ropa,
 * Es el modelo para cualquier objeto de tipo Ropa del programa.
 */
public class Ropa implements Producto {
    private String nombre;
    private double precio;
    private String talla;
    private String material;

    public Ropa(String nombre, double precio, String talla, String material) {
        this.nombre = nombre;
        this.precio = precio;
        this.talla = talla;
        this.material = material;
    }

    @Override
    public void aceptar(ProductoVisitor visitor) {
        visitor.visitarRopa(this);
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
        return "Ropa";
    }

    public String getTalla() {
        return talla;
    }

    public String getMaterial() {
        return material;
    }

}
