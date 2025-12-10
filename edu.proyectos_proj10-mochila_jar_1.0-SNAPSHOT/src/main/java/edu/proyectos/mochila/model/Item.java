/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.proyectos.mochila.model;

public class Item {
    public String nombre;
    public int peso;
    public int valor;

    public Item(String nombre, int peso, int valor) {
        this.nombre = nombre;
        this.peso = peso;
        this.valor = valor;
    }

    // Calculamos el ratio Valor/Peso para estrategias heurísticas (Greedy)
    public double getRatio() {
        return (double) valor / peso;
    }

    @Override
    public String toString() {
        return String.format("%s (P:%d, V:%d)", nombre, peso, valor);
    }
}