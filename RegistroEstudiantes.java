package com.mycompany.registroestudiantes;

import java.util.ArrayList;
import java.util.Scanner;

public class RegistroEstudiantes {

    public static void main(String[] args) {

        // Lista de estudiantes
        ArrayList<String> estudiantes = new ArrayList<>();

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- REGISTRO DE ESTUDIANTES ---");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Eliminar estudiante");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre del estudiante: ");
                    String nombre = teclado.nextLine();
                    estudiantes.add(nombre);
                    System.out.println("Estudiante agregado.");
                    break;

                case 2:
                    if (estudiantes.isEmpty()) {
                        System.out.println("No hay estudiantes registrados.");
                    } else {
                        System.out.println("\nLista de estudiantes:");
                        for (String est : estudiantes) {
                            System.out.println(est);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre del estudiante a eliminar: ");
                    String eliminar = teclado.nextLine();

                    if (estudiantes.remove(eliminar)) {
                        System.out.println("Estudiante eliminado.");
                    } else {
                        System.out.println("El estudiante no existe.");
                    }
                    break;

                case 4:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion inválida.");
            }

        } while (opcion != 4);
    }
}