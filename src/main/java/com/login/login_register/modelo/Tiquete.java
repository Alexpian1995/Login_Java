package com.login.login_register.modelo;



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "TIQUETE")
public class Tiquete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private float precio;

    @Column(name = "fecha_compra", nullable = false)
    private LocalDateTime fechaCompra;

    @ManyToOne
    @JoinColumn(name = "cliente_id", referencedColumnName = "id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "atraccion_id", referencedColumnName = "id")
    private Atraccion atraccion;

    // Constructores
    public Tiquete() {
        this.fechaCompra = LocalDateTime.now(); // Establece la fecha de compra por defecto
    }

    public Tiquete(String tipo, float precio, Cliente cliente, Atraccion atraccion) {
        this.tipo = tipo;
        this.precio = precio;
        this.fechaCompra = LocalDateTime.now();
        this.cliente = cliente;
        this.atraccion = atraccion;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDateTime fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Atraccion getAtraccion() {
        return atraccion;
    }

    public void setAtraccion(Atraccion atraccion) {
        this.atraccion = atraccion;
    }
}
