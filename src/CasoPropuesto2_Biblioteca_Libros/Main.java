/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CasoPropuesto2_Biblioteca_Libros;

/**
 *
 * @author paddy
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("--- Tarea 1: Creamos una biblioteca ---");
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Municipal");
        System.out.println("Biblioteca '" + miBiblioteca.getNombre() + "' creada.");

        System.out.println("\n--- Tarea 2: Crear al menos tres autores ---");
        Autor autor1 = new Autor("A001", "Gabriel Garcia Marquez", "Colombiana");
        Autor autor2 = new Autor("A002", "J.R.R. Tolkien", "Britanica");
        Autor autor3 = new Autor("A003", "Stephen King", "Estadounidense");
        System.out.println("Autores creados.");

        System.out.println("\n--- Tarea 3: Agregar 5 libros ---");
        miBiblioteca.agregarLibro("978-0307389732", "Cien anos de soledad", 1967, autor1);
        miBiblioteca.agregarLibro("978-0618640157", "El Senor de los Anillos", 1954, autor2);
        miBiblioteca.agregarLibro("978-0345339683", "El hobbit", 1937, autor2);
        miBiblioteca.agregarLibro("978-0307743657", "It (Eso)", 1986, autor3);
        miBiblioteca.agregarLibro("978-0451169518", "Misery", 1987, autor3);
        System.out.println("5 libros agregados.");

        System.out.println("\n--- Tarea 4: Listar todos los libros ---");
        miBiblioteca.listarLibros();

        System.out.println("\n--- Tarea 5: Buscar un libro por su ISBN ---");
        String isbnBuscar = "978-0618640157";
        System.out.println("Buscando ISBN: " + isbnBuscar);
        Libro libroEncontrado = miBiblioteca.buscarLibroPorIsbn(isbnBuscar);
        if (libroEncontrado != null) {
            libroEncontrado.mostrarInfo();
        } else {
            System.out.println("Libro no encontrado.");
        }

        System.out.println("\n--- Tarea 6: Filtrar libros por ano (1986) ---");
        miBiblioteca.filtrarLibrosPorAnio(1986);

        System.out.println("\n--- Tarea 7: Eliminar un libro por ISBN y listar restantes ---");
        String isbnEliminar = "978-0345339683";
        System.out.println("Eliminando ISBN: " + isbnEliminar);
        miBiblioteca.eliminarLibro(isbnEliminar);
        miBiblioteca.listarLibros();

        System.out.println("\n--- Tarea 8: Mostrar la cantidad total de libros ---");
        System.out.println("Cantidad total de libros: " + miBiblioteca.obtenerCantidadLibros());

        System.out.println("\n--- Tarea 9: Listar todos los autores disponibles ---");
        miBiblioteca.mostrarAutoresDisponibles();
    }
}