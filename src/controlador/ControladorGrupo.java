/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.Scanner;
import modelo.Alumno;

/**
 *
 * @author diazl
 */
public class ControladorGrupo {
    private Alumno[][] grupo;
    private int filas;
    private int columnas;
    private Scanner sc = new Scanner(System.in);

    public void crearGrupo() {
        System.out.print("Ingrese número de filas: ");
        filas = sc.nextInt();
        System.out.print("Ingrese número de columnas: ");
        columnas = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        grupo = new Alumno[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.println("Alumno [" + (i+1) + "," + (j+1) + "]:");
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Edad: ");
                int edad = sc.nextInt();
                sc.nextLine();
                System.out.print("Carrera: ");
                String carrera = sc.nextLine();
                System.out.print("Cuatrimestre: ");
                int cuatri = sc.nextInt();
                System.out.print("Promedio: ");
                double promedio = sc.nextDouble();
                sc.nextLine(); // limpiar

                grupo[i][j] = new Alumno(nombre, edad, carrera, cuatri, promedio);
            }
        }
    }

    public void promedioPorFila() {
        for (int i = 0; i < filas; i++) {
            double suma = 0;
            for (int j = 0; j < columnas; j++) {
                suma += grupo[i][j].getPromedio();
            }
            System.out.printf("La fila %d tiene un promedio de: %.2f\n", i + 1, suma / columnas);
        }
    }

    public void promedioEdadGrupal() {
        int sumaEdad = 0;
        int total = filas * columnas;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                sumaEdad += grupo[i][j].getEdad();
            }
        }
        System.out.printf("El promedio de edad grupal es: %.2f\n", (double)sumaEdad / total);
    }

    public void filaMasDestacada() {
        int filaTop = 0;
        double maxProm = 0;

        for (int i = 0; i < filas; i++) {
            double suma = 0;
            for (int j = 0; j < columnas; j++) {
                suma += grupo[i][j].getPromedio();
            }
            double prom = suma / columnas;
            if (prom > maxProm) {
                maxProm = prom;
                filaTop = i;
            }
        }
        System.out.printf("La fila más destacada es la fila: %d con un promedio de: %.2f\n", filaTop + 1, maxProm);
    }

    public void alumnoMasDestacado() {
        Alumno mejor = grupo[0][0];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (grupo[i][j].getPromedio() > mejor.getPromedio()) {
                    mejor = grupo[i][j];
                }
            }
        }
        System.out.printf("El alumno más destacado es: %s con un promedio de: %.2f\n", mejor.getNombre(), mejor.getPromedio());
    }
}

