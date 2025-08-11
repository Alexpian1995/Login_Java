package com.login.login_register.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;

@Entity
public class Atraccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Para autoincremento en la base de datos
    private Long id;
    private String nombre;
    private String descripcion;  // Nuevo campo para la descripción
    private String clasificacion; // Nuevo campo para la clasificación
    private String estado;  // Puede ser 'disponible', 'mantenimiento', 'no disponible'
    private Float alturaMinima;  // Nuevo campo para la altura mínima
    private Integer capacidadActual = 0;  // Valor por defecto de 0
    private Integer capacidadMaxima;  // Nuevo campo para la capacidad máxima
    private LocalDateTime ultimoMantenimiento;  // Nuevo campo para la fecha de último mantenimiento

    // Default constructor
    public Atraccion() {}

    // Constructor con todos los argumentos
    public Atraccion(Long id, String nombre, String descripcion, String clasificacion, String estado,
                     Float alturaMinima, Integer capacidadActual, Integer capacidadMaxima, LocalDateTime ultimoMantenimiento) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.clasificacion = clasificacion;
        this.estado = estado;
        this.alturaMinima = alturaMinima;
        this.capacidadActual = capacidadActual;
        this.capacidadMaxima = capacidadMaxima;
        this.ultimoMantenimiento = ultimoMantenimiento;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Float getAlturaMinima() {
        return alturaMinima;
    }

    public void setAlturaMinima(Float alturaMinima) {
        this.alturaMinima = alturaMinima;
    }

    public Integer getCapacidadActual() {
        return capacidadActual;
    }

    public void setCapacidadActual(Integer capacidadActual) {
        this.capacidadActual = capacidadActual;
    }

    public Integer getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(Integer capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public LocalDateTime getUltimoMantenimiento() {
        return ultimoMantenimiento;
    }

    public void setUltimoMantenimiento(LocalDateTime ultimoMantenimiento) {
        this.ultimoMantenimiento = ultimoMantenimiento;
    }

    // Optional: Override toString(), equals(), and hashCode()
    @Override
    public String toString() {
        return "Atraccion{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", clasificacion='" + clasificacion + '\'' +
                ", estado='" + estado + '\'' +
                ", alturaMinima=" + alturaMinima +
                ", capacidadActual=" + capacidadActual +
                ", capacidadMaxima=" + capacidadMaxima +
                ", ultimoMantenimiento=" + ultimoMantenimiento +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Atraccion atraccion = (Atraccion) obj;
        return id.equals(atraccion.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
