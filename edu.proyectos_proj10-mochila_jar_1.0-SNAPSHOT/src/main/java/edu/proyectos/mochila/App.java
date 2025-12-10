package edu.proyectos.mochila;

import java.util.Scanner;
import edu.proyectos.mochila.core.Proyecto10Controller;

/**
 * Aplicación de consola para el proyecto "Mochila 0-1".
 *
 * <p>Este programa está pensado para estudiantes de primer año.
 * El menú principal llama a métodos en el paquete core, donde vive
 * la lógica del algoritmo principal.</p>
 *
 * Diagrama ASCII de alto nivel:
 *
 *   [Usuario]
 *       |  (elige opción en el menú)
 *       v
 *     [App] ---> [CoreMain] ---> [Algoritmos / Modelos]
 *
 * Consejos para el estudiante:
 * - Lee primero esta clase para entender el flujo general.
 * - Luego navega al paquete core/ para ver la lógica de negocio.
 * - Finalmente revisa el paquete model/ para entender las estructuras de datos.
 */
public class App {
    private final Scanner scanner = new Scanner(System.in);
    private final Proyecto10Controller controller = new Proyecto10Controller();

    public static void main(String[] args) {
        new App().run();
    }

    /**
     * Bucle principal de la aplicación.
     */
    public void run() {
        int option;
        do {
            printMenu();
            option = readInt();
            switch (option) {
                case 1 -> controller.demoCargarDatos();
                case 2 -> controller.demoOperacionPrincipal();
                case 3 -> controller.demoTareaEstudiante();
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida, intenta nuevamente.");
            }
        } while (option != 0);
    }

    private void printMenu() {
        System.out.println("========================================");
        System.out.println("  PROYECTO: Mochila 0-1");
        System.out.println("  Descripción: Programación dinámica para mochila 0/1");
        System.out.println("========================================");
        System.out.println("1) Cargar datos de ejemplo");
        System.out.println("2) Ejecutar operación principal");
        System.out.println("3) Ejecutar tarea del estudiante (usa métodos TODO)");
        System.out.println("0) Salir");
        System.out.print("Elige una opción: ");
    }

    private int readInt() {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada no válida. Ingresa un número: ");
            }
        }
    }

    /**
     * EXAMEN:
     * 1) Explica qué responsabilidad tiene la clase App en comparación con las clases del paquete core.
     *Tiene la funcion de ejecutar la interfaz, asi mismo llamar a los metodos que se encuentran en el paquete core para que empieze la parte de los calculos.
     * 2) ¿Por qué es buena idea validar la entrada del usuario? Da un ejemplo de caso borde.
     *Para que no se obtengan valores incorrectos, lo cual puede provocar un crasheo.
     * 3) Si quisieras agregar una nueva opción de menú, ¿qué pasos seguirías en esta clase y en core?
     *Primero se debe agregar en el switch principal de app.java, luego en el printMenu, y por ultimo generar un metodo que se pueda llamar del controller.
     */
}
