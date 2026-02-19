/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universidad.primer_proyecto.model;

/**
 *
 * @author M. Tovar
 */
public class Tarea {
    private Integer id;
    private String descripcion;
    private boolean completa;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isCompleta() {
        return completa;
    }

    public void setCompleta(boolean completa) {
        this.completa = completa;
    }

    public Tarea(Integer id, String descripcion, boolean completa) {
        this.id = id;
        this.descripcion = descripcion;
        this.completa = completa;
    }

    @Override
    public String toString() {
        return "Tarea{" + "id=" + id + ", descripcion=" + descripcion + ", completa=" + completa + '}';
    }
    
    
}
