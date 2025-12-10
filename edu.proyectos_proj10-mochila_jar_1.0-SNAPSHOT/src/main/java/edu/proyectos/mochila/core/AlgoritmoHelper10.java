package edu.proyectos.mochila.core;

/**
 * Clase de apoyo para operaciones relacionadas con Programación dinámica para mochila 0/1.
 * Algunos métodos están completamente implementados,
 * mientras que otros contienen TODO para que el estudiante
 * practique la implementación.
 */

import edu.proyectos.mochila.model.Item;
import java.util.*;

public class AlgoritmoHelper10 {

    /**
     * Solución EXACTA usando Programación Dinámica.
     * Complejidad: O(N * Capacidad).
     * Retorna la lista de ítems seleccionados para maximizar el valor.
     */
    public List<Item> resolverMochilaDP(int capacidadMaxima, List<Item> items) {
        int n = items.size();
        // dp[i][w] = valor máximo usando primeros i ítems con capacidad w
        int[][] dp = new int[n + 1][capacidadMaxima + 1];

        // 1. Llenado de la Tabla (Bottom-Up)
        for (int i = 1; i <= n; i++) {
            Item itemActual = items.get(i - 1); // Ajuste de índice
            for (int w = 0; w <= capacidadMaxima; w++) {
                if (itemActual.peso <= w) {
                    // Decisión: ¿Mejor incluirlo o dejarlo fuera?
                    int valorIncluyendo = itemActual.valor + dp[i - 1][w - itemActual.peso];
                    int valorExcluyendo = dp[i - 1][w];
                    dp[i][w] = Math.max(valorIncluyendo, valorExcluyendo);
                } else {
                    // No cabe, obligatoriamente lo dejamos fuera
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // 2. Reconstrucción de la Solución (Backtracking sobre la tabla)
        // Recorremos la tabla hacia atrás para ver qué decisiones tomamos.
        List<Item> seleccionados = new ArrayList<>();
        int w = capacidadMaxima;
        for (int i = n; i > 0; i--) {
            // Si el valor viene de arriba (dp[i-1][w]), significa que NO incluimos el ítem.
            // Si es diferente, significa que SÍ lo incluimos.
            if (dp[i][w] != dp[i - 1][w]) {
                Item itemTomado = items.get(i - 1);
                seleccionados.add(itemTomado);
                w = w - itemTomado.peso;
            }
        }

        return seleccionados;
    }

    /**
     * Solución HEURÍSTICA (Greedy) - Para comparar (Reto).
     * Ordena por densidad (Valor/Peso) y agarra lo que pueda.
     * NO garantiza la solución óptima en Mochila 0/1.
     */
    public List<Item> resolverMochilaGreedy(int capacidadMaxima, List<Item> items) {
        List<Item> copiaItems = new ArrayList<>(items);
        // Ordenar: Mayor valor por kilo primero
        copiaItems.sort((a, b) -> Double.compare(b.getRatio(), a.getRatio()));

        List<Item> seleccionados = new ArrayList<>();
        int pesoActual = 0;

        for (Item item : copiaItems) {
            if (pesoActual + item.peso <= capacidadMaxima) {
                seleccionados.add(item);
                pesoActual += item.peso;
            }
        }
        return seleccionados;
    }
}