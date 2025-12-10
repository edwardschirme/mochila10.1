package edu.proyectos.mochila.model;

/**
 * Modelo de datos más específico para el proyecto "Mochila 0-1".
 * Puedes ampliar esta clase con más campos según lo necesites.
 */
public class DetailEntity10 extends BaseEntity {

    private String descripcion;

    public DetailEntity10(String nombre, String descripcion) {
        super(nombre);
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}