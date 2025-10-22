/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CasoPractico1_Sistema_Stock;

/**
 *
 * @author paddy
 */
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        System.out.println("--- Tarea 1: Agregar 5 productos ---");
        inventario.agregarProducto(new Producto("A001", "Arroz Kilo", 1500.50, 100, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("A002", "Leche Litro", 950.00, 150, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("E001", "Smart TV 50\"", 850000.00, 10, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("R001", "Remera Algodon", 25000.00, 50, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("H001", "Juego de Sabanas", 45000.00, 30, CategoriaProducto.HOGAR));
        System.out.println("Productos agregados.");

        System.out.println("\n--- Tarea 2: Listar todos los productos ---");
        inventario.listarProductos();

        System.out.println("\n--- Tarea 3: Buscar producto por ID (E001) ---");
        Producto buscado = inventario.buscarProductoPorId("E001");
        if (buscado != null) {
            buscado.mostrarInfo();
        } else {
            System.out.println("Producto no encontrado.");
        }

        System.out.println("\n--- Tarea 4: Filtrar por categoria (ALIMENTOS) ---");
        ArrayList<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        for (Producto p : alimentos) {
            p.mostrarInfo();
        }

        System.out.println("\n--- Tarea 5: Eliminar producto (R001) y listar ---");
        inventario.eliminarProducto("R001");
        System.out.println("Producto R001 eliminado.");
        inventario.listarProductos();

        System.out.println("\n--- Tarea 6: Actualizar stock (A001) ---");
        inventario.actualizarStock("A001", 120);
        System.out.println("Stock de Arroz actualizado:");
        inventario.buscarProductoPorId("A001").mostrarInfo();

        System.out.println("\n--- Tarea 7: Mostrar total de stock ---");
        System.out.println("Stock total en inventario: " + inventario.obtenerTotalStock());

        System.out.println("\n--- Tarea 8: Mostrar producto con mayor stock ---");
        Producto mayorStock = inventario.obtenerProductoConMayorStock();
        if (mayorStock != null) {
            System.out.println("Producto con mayor stock:");
            mayorStock.mostrarInfo();
        }

        System.out.println("\n--- Tarea 9: Filtrar precios entre $1000 y $50000 ---");
        ArrayList<Producto> rangoPrecios = inventario.filtrarProductosPorPrecio(1000.00, 50000.00);
        for (Producto p : rangoPrecios) {
            p.mostrarInfo();
        }
        
        System.out.println("\n--- Tarea 10: Mostrar categorias disponibles ---");
        inventario.mostrarCategoriasDisponibles();
    }
}