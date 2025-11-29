import Productos.*;
import Visitor.*;

public class LauncherPatronVisitor {
    public static void main(String[] args) throws Exception {
        Tienda tienda = new Tienda();

        System.out.println("Primero agregamos productos a nuestra tienda\n");

        tienda.agregarProducto(new Libro("Cien años de soledad", 45000, "Gabriel García Márquez", 496));
        tienda.agregarProducto(new Libro("El Principito", 25000, "Antoine de Saint-Exupéry", 96));
        tienda.agregarProducto(new Ropa("Camiseta deportiva", 35000, "M", "Poliéster"));
        tienda.agregarProducto(new Ropa("Chaqueta de cuero", 180000, "L", "Cuero genuino"));
        tienda.agregarProducto(new Electronica("Laptop HP", 2500000, "HP", 12));
        tienda.agregarProducto(new Electronica("Audífonos Bluetooth", 120000, "Sony", 6));

        tienda.mostrarProductos();

        System.out.println("Ajuste especifico 1: Aplicar descuentos por categoría\n");

        ProductoVisitor visitorDescuento = new VisitorDescuento();
        tienda.aplicarVisitor(visitorDescuento);

        System.out.println("Ajuste especifico 2: Generar etiquetas de productos\n");

        ProductoVisitor visitorEtiqueta = new VisitorEtiqueta();
        tienda.aplicarVisitor(visitorEtiqueta);
    }
}
