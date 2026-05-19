package SistemaInventario1;

public class Producto {
     
    // Atributos
    private int id;
    private String nombre;
    private int cantidad;
    private double precio;

    // Constructor
    public Producto(int id, String nombre, int cantidad, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    // Setter para actualizar cantidad
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Mostrar información
    public void mostrarProducto() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio: $" + precio);
        System.out.println("----------------------");
    }
}
    
    

