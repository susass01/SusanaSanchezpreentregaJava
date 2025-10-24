package src.model;

public class Producto extends Articulo {
    public Producto(int id, String descripcion, double precio) {
        super(id, descripcion, precio);
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("ID: " + getId() +
                " | Descripción: " + getDescripcion() +
                " | Precio: $" + getPrecio());
    }
}