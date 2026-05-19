package SistemaInventario1;

import java.util.ArrayList;

public class Inventario {
    
    private ArrayList<Producto> productos;

    // Constructor
    public Inventario() {
        productos = new ArrayList<>();
    }

    // Agregar producto
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Producto agregado correctamente.");
    }

    // Mostrar productos
    public void mostrarInventario() {

        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        for (Producto p : productos) {
            p.mostrarProducto();
        }
    }

    // Buscar producto por ID
    public Producto buscarProducto(int id) {

        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // Actualizar stock
    public void actualizarCantidad(int id, int nuevaCantidad) {

        Producto p = buscarProducto(id);

        if (p != null) {
            p.setCantidad(nuevaCantidad);
            System.out.println("Cantidad actualizada.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}
    
