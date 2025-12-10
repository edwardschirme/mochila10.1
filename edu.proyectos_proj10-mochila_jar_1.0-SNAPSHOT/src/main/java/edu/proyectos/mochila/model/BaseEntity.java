package edu.proyectos.mochila.model;

/**
 * Clase base muy sencilla para representar una entidad con un nombre.
 */
public class BaseEntity {
    private String nombre;

    public BaseEntity(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}