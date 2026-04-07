package Ecommerce;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class AppTienda {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Carrito miCarrito = new Carrito();

        // 1. Creamos un catálogo de productos disponibles
        List<Producto> catalogo = new ArrayList<>();
        catalogo.add(new Producto("Laptop", 1200.0, 10));
        catalogo.add(new Producto("Mouse", 25.0, 50));
        catalogo.add(new Producto("Teclado", 45.0, 30));
        catalogo.add(new Producto("Monitor", 300.0, 15));

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- BIENVENIDO A LA TIENDA ---");
            System.out.println("Seleccione un producto para agregar al carrito:");

            // Mostrar el catálogo con números
            for (int i = 0; i < catalogo.size(); i++) {
                System.out.println((i + 1) + ". " + catalogo.get(i).getNombre() + " ($" + catalogo.get(i).getPrecio() + ")");
            }
            System.out.println("0. Finalizar compra y ver total");
            System.out.print("Opción: ");

            opcion = leer.nextInt();

            if (opcion > 0 && opcion <= catalogo.size()) {
                // Seleccionamos el producto del catálogo (opcion - 1 porque la lista empieza en 0)
                Producto elegido = catalogo.get(opcion - 1);

                // Agregamos al carrito
                miCarrito.agregarProducto(elegido);
                System.out.println("¡" + elegido.getNombre() + " agregado con éxito!");
            } else if (opcion != 0) {
                System.out.println("Opción no válida, intenta de nuevo.");
            }
        }

        // 2. Al salir del bucle, mostramos el resumen
        System.out.println("\n--- RESUMEN DE TU COMPRA ---");
        miCarrito.listar();
        System.out.println("TOTAL FINAL: $" + miCarrito.calcularTotal());
        System.out.println("¡Gracias por su compra!");

        leer.close();
    }
}
