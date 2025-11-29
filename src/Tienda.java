import java.util.ArrayList;
import java.util.List;

import Productos.Producto;
import Visitor.ProductoVisitor;

/**
 * Esta clase funciona como intermediario entre los productos y los visitores.
 */
class Tienda {
    private List<Producto> productos;

    public Tienda() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }

    public void aplicarVisitor(ProductoVisitor visitor) {
        for (Producto producto : productos) {
            producto.aceptar(visitor);
            System.out.println();
        }
    }

    public void mostrarProductos() {
        System.out.println("\nLista de productos (" + productos.size() + " items):");
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            System.out.println((i + 1) + ". " + p.getCategoria() + ": "
                    + p.getNombre() + ", $" + p.getPrecio());
        }
        System.out.println();
    }
}
