package edu.proyectos.mochila.core;

import edu.proyectos.mochila.model.Item;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de manejar la lista de items utilizada por el proyecto.
 *
 * Mantiene:
 *  - Items predeterminados
 *  - Items agregados por el usuario
 *
 * Permite:
 *  - Agregar items
 *  - Quitar items
 *  - Mostrar items
 *  - Reiniciar a los predeterminados
 *
 * ==============================================================
 * NOTA: Todo lo agregado está claramente marcado como (NUEVO)
 * ==============================================================
 */
public class ItemManager10 {

    // ==============================================================
    //  (NUEVO) Lista de items en memoria
    // ==============================================================
    private final List<Item> items = new ArrayList<>();

    // ==============================================================
    //  (NUEVO) Lista fija de ítems predeterminados
    // ==============================================================
    private final List<Item> predeterminados = List.of(
            new Item("Laptop", 3, 1200),
            new Item("Libro", 1, 300),
            new Item("Botella Agua", 2, 150),
            new Item("Casaca", 2, 250),
            new Item("Comida", 1, 200)
    );

    // ==============================================================
    //  (NUEVO) Constructor: carga predeterminados a memoria
    // ==============================================================
    public ItemManager10() {
        items.addAll(predeterminados);
    }

    // ==============================================================
    //  (NUEVO) Devuelve la lista de items actual
    // ==============================================================
    public List<Item> getItems() {
        return items;
    }

    // ==============================================================
    //  (NUEVO) Agregar item
    // ==============================================================    
    public void agregarItem(String nombre, int peso, int valor) {
        items.add(new Item(nombre, peso, valor));
    }

    // ==============================================================
    //  (NUEVO) Quitar item por índice
    // ==============================================================
    public boolean quitarItem(int index) {
        if (index < 0 || index >= items.size()) {
            return false;
        }
        items.remove(index);
        return true;
    }

    // ==============================================================
    //  (NUEVO) Mostrar items disponibles
    // ==============================================================
    public void mostrarItems() {
        if (items.isEmpty()) {
            System.out.println("No hay items disponibles.");
            return;
        }

        System.out.println("====== ITEMS DISPONIBLES ======");
        for (int i = 0; i < items.size(); i++) {
            Item it = items.get(i);
            System.out.printf("[%d] %s (peso=%d, valor=%d)\n",
                    i, it.nombre, it.peso, it.valor);
        }
    }

    // ==============================================================
    //  (NUEVO) Reiniciar a items predeterminados
    // ==============================================================
    public void reiniciarPredeterminados() {
        items.clear();
        items.addAll(predeterminados);
    }
}