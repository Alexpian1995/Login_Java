package com.login.login_register.modelo;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "CLIENTE")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 50)
    private String documento;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String correo;

    @Column(name = "estatura")
    private float estatura;

    private int edad;

    @Column(name = "frecuencia_visitas", nullable = false, columnDefinition = "INT DEFAULT 0")
    private int frecuenciaVisitas;

    @Column(name = "contacto_emergencia", length = 100)
    private String contactoEmergencia;

    @Column(name = "telefono_contacto", length = 15)
    private String telefonoContacto;

    @Column(name = "fecha_registro", nullable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime fechaRegistro;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private boolean publicidad;

    @PrePersist
    protected void onCreate() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
    }

    // Método para verificar si el cliente es menor de edad
    public boolean esMenorDeEdad() {
        return this.edad < 18;
    }

    // Método para determinar si el cliente es frecuente
    public boolean esFrecuente() {
        return frecuenciaVisitas >= 10; // Definir el umbral de visitas para que sea frecuente
    }

    // Lógica que actualiza la publicidad dependiendo de la edad y frecuencia
    public void actualizarPublicidad() {
        if (esMenorDeEdad()) {
            this.publicidad = false; // Los menores no reciben publicidad
        } else if (esFrecuente()) {
            this.publicidad = true; // Los clientes frecuentes pueden recibir publicidad
        } else {
            this.publicidad = false; // Otros clientes no reciben publicidad
        }
    }

    // Getters y setters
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

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public float getEstatura() {
        return estatura;
    }

    public void setEstatura(float estatura) {
        this.estatura = estatura;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
        actualizarPublicidad(); // Actualizamos la publicidad cuando se establece la edad
    }

    public int getFrecuenciaVisitas() {
        return frecuenciaVisitas;
    }

    public void setFrecuenciaVisitas(int frecuenciaVisitas) {
        this.frecuenciaVisitas = frecuenciaVisitas;
        actualizarPublicidad(); // Actualizamos la publicidad cuando se establece la frecuencia de visitas
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isPublicidad() {
        return publicidad;
    }

    public void setPublicidad(boolean publicidad) {
        this.publicidad = publicidad;
    }
}

