package edu.proyectos.mochila.core;

import edu.proyectos.mochila.model.*;
import java.util.*;

/**
 * Clase principal de coordinación del proyecto "Mochila 0-1".
 * Se encarga de orquestar las llamadas a las clases de algoritmo
 * y de ofrecer métodos sencillos que puedan ser invocados desde App.
 *
 * Algoritmos principales en este proyecto: Programación dinámica para mochila 0/1.
 *
 * Diagrama ASCII de colaboración:
 *
 *   [App] ---> [Proyecto10Controller] ---> [AlgoritmoCore] ---> [Modelos]
 *
 * Consejos para el estudiante:
 * - Este es un buen punto de entrada para entender el flujo de alto nivel.
 * - No implementes aquí toda la lógica; delega a otras clases del paquete core.
 * - Mantén métodos pequeños y con nombres descriptivos.
 */
public class Proyecto10Controller {

    private final List<BaseEntity> datos = new ArrayList<>();

    // >>> NUEVO: Lista de inventario permanente del sistema
    private final List<Item> inventario = new ArrayList<>();
    // <<< FIN NUEVO


    /**
     * Carga algunos datos de ejemplo en memoria.
     */
    public void demoCargarDatos() {
        datos.clear();
        datos.add(new BaseEntity("Ejemplo 1"));
        datos.add(new BaseEntity("Ejemplo 2"));
        datos.add(new BaseEntity("Ejemplo 3"));
        System.out.println("Datos de ejemplo cargados: " + datos.size());
    }

    /**
     * Ejecuta una operación principal de demostración, usando
     * las clases de algoritmo del paquete core.
     */
    public void demoOperacionPrincipal() {
        if (datos.isEmpty()) {
            System.out.println("Primero debes cargar los datos (opción 1).");
            return;
        }
        System.out.println("Ejecutando operación principal sobre " + datos.size() + " elementos...");
        for (BaseEntity e : datos) {
            System.out.println(" - " + e.getNombre());
        }
    }

    /**
     * Método del estudiante.
     */
    public void demoTareaEstudiante() {
        Scanner scanner = new Scanner(System.in);
        AlgoritmoHelper10 helper = new AlgoritmoHelper10();

        System.out.println("\n=== MOCHILA 0/1 (Optimización) ===");

        // >>> NUEVO: inicializamos inventario con valores por defecto SOLO si está vacío
        if (inventario.isEmpty()) {
            inventario.add(new Item("Lingote Oro", 10, 60));
            inventario.add(new Item("Plata Pura", 20, 100));
            inventario.add(new Item("Bronce Antiguo", 30, 120));
        }
        // <<< FIN NUEVO


        // >>> NUEVO: menú para gestionar inventario ANTES del cálculo
        gestionarInventario();
        // <<< FIN NUEVO


        System.out.print("\nIngrese Capacidad de la Mochila (Sugerido: 50): ");
        int capacidad = 50;
        try {
            String input = scanner.nextLine();
            if (!input.isBlank()) capacidad = Integer.parseInt(input);
        } catch (Exception e) {
            System.out.println("Entrada inválida, usando 50 por defecto.");
        }

        // 2. Ejecutar Greedy (La forma rápida pero a veces errónea)
        System.out.println("\n--- Estrategia GREEDY (Heurística) ---");
        long t1 = System.nanoTime();
        List<Item> resGreedy = helper.resolverMochilaGreedy(capacidad, inventario);
        long t2 = System.nanoTime();
        mostrarResultados(resGreedy, t2 - t1);

        // 3. Ejecutar DP (La forma exacta)
        System.out.println("\n--- Estrategia DINÁMICA (Exacta) ---");
        long t3 = System.nanoTime();
        List<Item> resDP = helper.resolverMochilaDP(capacidad, inventario);
        long t4 = System.nanoTime();
        mostrarResultados(resDP, t4 - t3);
    }



    // >>> NUEVO MÉTODO COMPLETO: Gestión de inventario antes del algoritmo
    private void gestionarInventario() {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Gestión de Ítems Disponibles ===");
            System.out.println("1. Mostrar ítems");
            System.out.println("2. Agregar ítem");
            System.out.println("3. Quitar ítem");
            System.out.println("4. Restaurar Inventario Predeterminado");
            System.out.println("5. Continuar con el algoritmo");
            System.out.print("Seleccione opción: ");

            String op = sc.nextLine();

            switch (op) {
                case "1":
                    System.out.println("\nInventario actual:");
                    if (inventario.isEmpty()) {
                        System.out.println("(Inventario vacío)");
                    } else {
                        for (int i = 0; i < inventario.size(); i++) {
                            System.out.println((i + 1) + ". " + inventario.get(i));
                        }
                    }
                    break;

                case "2":
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();

                    System.out.print("Peso: ");
                    int p = Integer.parseInt(sc.nextLine());

                    System.out.print("Valor: ");
                    int v = Integer.parseInt(sc.nextLine());

                    inventario.add(new Item(n, p, v));
                    System.out.println("Ítem agregado.");
                    break;

                case "3":
                    if (inventario.isEmpty()) {
                        System.out.println("No hay ítems para eliminar.");
                        break;
                    }
                    System.out.print("Número del ítem a eliminar: ");
                    int pos = Integer.parseInt(sc.nextLine()) - 1;

                    if (pos >= 0 && pos < inventario.size()) {
                        inventario.remove(pos);
                        System.out.println("Ítem eliminado.");
                    } else {
                        System.out.println("Índice no válido.");
                    }
                    break;

                case "4":
                    inventario.clear();
                    inventario.add(new Item("Lingote Oro", 10, 60));
                    inventario.add(new Item("Plata Pura", 20, 100));
                    inventario.add(new Item("Bronce Antiguo", 30, 120));
                    System.out.println("Inventario restaurado.");
                    break;

                case "5":
                    System.out.println("Continuando...");
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    // <<< FIN NUEVO MÉTODO



    private void mostrarResultados(List<Item> items, long nanosegundos) {
        int pesoTotal = items.stream().mapToInt(i -> i.peso).sum();
        int valorTotal = items.stream().mapToInt(i -> i.valor).sum();

        System.out.println("Ítems seleccionados: " + items);
        System.out.println("Peso Total: " + pesoTotal);
        System.out.println("VALOR TOTAL: " + valorTotal);
        System.out.println("Tiempo cálculo: " + nanosegundos + " ns");
    }
}