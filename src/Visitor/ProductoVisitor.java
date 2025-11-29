package Visitor;

import Productos.*;

/**
 * Interface que establece los metodos para visitar cualquiera de nuestros
 * productos
 */
public interface ProductoVisitor {
    void visitarLibro(Libro libro);

    void visitarRopa(Ropa ropa);

    void visitarElectronica(Electronica electronica);
}