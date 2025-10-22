/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio_Universidad_Profesor_Curso;

/**
 *
 * @author paddy
 */
public class Main {
    public static void main(String[] args) {
        Universidad utn = new Universidad("UTN - Programacion II");

        System.out.println("--- Tarea 1 y 2: Crear y agregar 3 Profesores y 5 Cursos ---");
        Profesor prof1 = new Profesor("P001", "Ana Gomez", "Sistemas");
        Profesor prof2 = new Profesor("P002", "Luis Castro", "Matematica");
        Profesor prof3 = new Profesor("P003", "Marta Solis", "Bases de Datos");

        utn.agregarProfesor(prof1);
        utn.agregarProfesor(prof2);
        utn.agregarProfesor(prof3);

        Curso c1 = new Curso("C101", "Programacion I");
        Curso c2 = new Curso("C102", "Algebra");
        Curso c3 = new Curso("C103", "Bases de Datos I");
        Curso c4 = new Curso("C104", "Sistemas Operativos");
        Curso c5 = new Curso("C105", "Programacion II");

        utn.agregarCurso(c1);
        utn.agregarCurso(c2);
        utn.agregarCurso(c3);
        utn.agregarCurso(c4);
        utn.agregarCurso(c5);

        System.out.println("\n--- Tarea 3: Asignar Profesores a Cursos ---");
        utn.asignarProfesorACurso("C101", "P001");
        utn.asignarProfesorACurso("C105", "P001");
        utn.asignarProfesorACurso("C102", "P002");
        utn.asignarProfesorACurso("C103", "P003");
        utn.asignarProfesorACurso("C104", "P001");

        System.out.println("\n--- Tarea 4: Listar Cursos (con profesor) ---");
        utn.listarCursos();

        System.out.println("\n--- Tarea 4: Listar Profesores (con sus cursos) ---");
        prof1.listarCursos();
        prof2.listarCursos();
        prof3.listarCursos();

        System.out.println("\n--- Tarea 5: Cambiar profesor de 'Sistemas Operativos' (C104) ---");
        utn.asignarProfesorACurso("C104", "P003");
        utn.buscarCursoPorCodigo("C104").mostrarInfo();
        prof1.listarCursos();
        prof3.listarCursos();

        System.out.println("\n--- Tarea 6: Remover un curso (Algebra C102) ---");
        utn.eliminarCurso("C102");
        prof2.listarCursos();
        utn.listarCursos();

        System.out.println("\n--- Tarea 7: Remover un profesor (Marta Solis P003) ---");
        utn.eliminarProfesor("P003");
        utn.buscarCursoPorCodigo("C103").mostrarInfo();
        utn.buscarCursoPorCodigo("C104").mostrarInfo();

        System.out.println("\n--- Tarea 8: Reporte de Cursos por Profesor ---");
        utn.mostrarReporteCursosPorProfesor();
    }
}