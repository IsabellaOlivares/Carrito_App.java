package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    // Lista de objetos tipo Producto
    private List<Producto> listaProductos;

    public Carrito() {
        this.listaProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        this.listaProductos.add(p);
    }

    // --- MÉTODOS QUE FALTABAN (CORRECCIÓN) ---

    // 1. Método para listar los productos (Línea 48 de AppTienda)
    public void listar() {
        System.out.println("--- Productos en el Carrito ---");
        for (Producto p : listaProductos) {
            // Asumiendo que Producto tiene un método getNombre()
            System.out.println("- " + p.getNombre());
        }
    }

    // 2. Método para calcular el total (Línea 49 de AppTienda)
    public double calcularTotal() {
        double total = 0;
        for (Producto p : listaProductos) {
            // Asumiendo que Producto tiene un método getPrecio()
            total += p.getPrecio();
        }
        return total;
    }
}
