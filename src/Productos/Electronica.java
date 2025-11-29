package Productos;

import Visitor.ProductoVisitor;

/**
 * En esta clase definimos un producto concreto: Electronica,
 * Es el modelo para cualquier objeto de tipo Electronica del programa.
 */
public class Electronica implements Producto {
    private String nombre;
    private double precio;
    private String marca;
    private int garantia;

    public Electronica(String nombre, double precio, String marca, int garantia) {
        this.nombre = nombre;
        this.precio = precio;
        this.marca = marca;
        this.garantia = garantia;
    }

    @Override
    public void aceptar(ProductoVisitor visitor) {
        visitor.visitarElectronica(this);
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
        return "Electronica";
    }

    public String getMarca() {
        return marca;
    }

    public int getGarantia() {
        return garantia;
    }

}
