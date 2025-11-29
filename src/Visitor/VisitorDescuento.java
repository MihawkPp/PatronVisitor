package Visitor;

import Productos.*;

/**
 * Clase visitora que aplica descuentos como una operacion especial sobre los
 * productos.
 */
public class VisitorDescuento implements ProductoVisitor {

    @Override
    public void visitarLibro(Libro libro) {
        double descuento = 0.15;
        double precioConDescuento = libro.getPrecio() * (1 - descuento);

        System.out.println("LIBRO: " + libro.getNombre());
        System.out.println("Precio original: $" + libro.getPrecio());
        System.out.println("Descuento aplicado: " + (int) (descuento * 100) + "%");
        System.out.println("Precio Con Descuento: $" + precioConDescuento);
    }

    @Override
    public void visitarRopa(Ropa ropa) {
        double descuento = 0.25;
        double precioConDescuento = ropa.getPrecio() * (1 - descuento);

        System.out.println("ROPA: " + ropa.getNombre());
        System.out.println("Precio original: $" + ropa.getPrecio());
        System.out.println("Descuento aplicado: " + (int) (descuento * 100) + "%");
        System.out.println("Precio Con Descuento: $" + precioConDescuento);
    }

    @Override
    public void visitarElectronica(Electronica electronica) {
        double descuento = 0.10;
        double precioConDescuento = electronica.getPrecio() * (1 - descuento);

        System.out.println("ELECTRÓNICA: " + electronica.getNombre());
        System.out.println("Precio original: $" + electronica.getPrecio());
        System.out.println("Descuento aplicado: " + (int) (descuento * 100) + "%");
        System.out.println("Precio Con Descuento: $" + precioConDescuento);
    }
}
