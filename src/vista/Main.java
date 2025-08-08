/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vista;
   import controlador.GrupoControlador;
   import java.util.Scanner;

/**
 *
 * @author diazl
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        GrupoControlador grupo = new GrupoControlador();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Crear grupo y capturar datos");
            System.out.println("2. Ver promedio por fila");
            System.out.println("3. Ver promedio edad grupal");
            System.out.println("4. Ver fila más destacada");
            System.out.println("5. Ver alumno más destacado");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> grupo.crearGrupo();
                case 2 -> grupo.promedioPorFila();
                case 3 -> grupo.promedioEdadGrupal();
                case 4 -> grupo.filaMasDestacada();
                case 5 -> grupo.alumnoMasDestacado();
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 6);
    }


        
    }
    
}
