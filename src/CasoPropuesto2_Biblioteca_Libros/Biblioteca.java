/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CasoPropuesto2_Biblioteca_Libros;

/**
 *
 * @author paddy
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        Libro nuevoLibro = new Libro(isbn, titulo, anioPublicacion, autor);
        this.libros.add(nuevoLibro);
    }

    public void listarLibros() {
        System.out.println("--- Listado de Libros en " + nombre + " ---");
        for (Libro libro : libros) {
            libro.mostrarInfo();
            System.out.println("--------------------");
        }
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public void eliminarLibro(String isbn) {
        libros.removeIf(libro -> libro.getIsbn().equals(isbn));
    }

    public int obtenerCantidadLibros() {
        return this.libros.size();
    }

    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("--- Libros publicados en " + anio + " ---");
        boolean encontrados = false;
        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                libro.mostrarInfo();
                encontrados = true;
            }
        }
        if (!encontrados) {
            System.out.println("No se encontraron libros para ese anio.");
        }
    }

    public void mostrarAutoresDisponibles() {
        System.out.println("--- Autores Disponibles en " + nombre + " ---");
        Set<Autor> autores = new HashSet<>();
        for (Libro libro : libros) {
            autores.add(libro.getAutor());
        }
        
        for (Autor autor : autores) {
            autor.mostrarInfo();
        }
    }
}