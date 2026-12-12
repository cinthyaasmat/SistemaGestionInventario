
package clases;

import java.time.LocalDateTime;

public class Rol {
    
    private int idRol;
    private String nombre;
    private String descripcion;
    private LocalDateTime fechaCreacion;

    // Constructor vacío
    public Rol() {
    }

    // Constructor para registrar un nuevo rol
    public Rol(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Constructor completo
    public Rol(int idRol, String nombre, String descripcion,
               LocalDateTime fechaCreacion) {
        this.idRol = idRol;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaCreacion = fechaCreacion;
    }

    // Getters y Setters
    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
