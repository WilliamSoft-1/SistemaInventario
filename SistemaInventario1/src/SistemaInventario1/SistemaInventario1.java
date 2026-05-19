package SistemaInventario1;

import java.util.Scanner;

public class SistemaInventario1 {

    public static void main(String[] args) {
       
        Scanner entrada = new Scanner(System.in);

        Inventario inventario = new Inventario();

        int opcion;

        do {

            System.out.println("===== SISTEMA DE INVENTARIO =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar cantidad");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();

            switch(opcion) {

                case 1:

                    System.out.print("ID: ");
                    int id = entrada.nextInt();

                    entrada.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Cantidad: ");
                    int cantidad = entrada.nextInt();

                    System.out.print("Precio: ");
                    double precio = entrada.nextDouble();

                    Producto nuevo = new Producto(id, nombre, cantidad, precio);

                    inventario.agregarProducto(nuevo);

                    break;

                case 2:

                    inventario.mostrarInventario();

                    break;

                case 3:

                    System.out.print("Ingrese ID: ");
                    int buscarId = entrada.nextInt();

                    Producto encontrado = inventario.buscarProducto(buscarId);

                    if (encontrado != null) {
                        encontrado.mostrarProducto();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }

                    break;

                case 4:

                    System.out.print("Ingrese ID: ");
                    int actualizarId = entrada.nextInt();

                    System.out.print("Nueva cantidad: ");
                    int nuevaCantidad = entrada.nextInt();

                    inventario.actualizarCantidad(actualizarId, nuevaCantidad);

                    break;

                case 5:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while(opcion != 5);

        entrada.close();
    }
}