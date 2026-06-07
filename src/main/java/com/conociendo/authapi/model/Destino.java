package com.conociendo.authapi.model;

// =====================================================
// Archivo: Destino.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Entidad que representa un destino turistico
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad JPA que mapea la tabla 'destinos' en MySQL.
 * Representa un destino turistico disponible en Conociendo.com.
 */
@Entity
@Table(name = "destinos")
public class Destino {

    /** Identificador unico del destino */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre del destino turistico */
    @Column(nullable = false, length = 150)
    private String nombre;

    /** Descripcion detallada del destino */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    /** Pais donde se ubica el destino */
    @Column(nullable = false, length = 100)
    private String pais;

    /** Ciudad donde se ubica el destino */
    @Column(nullable = false, length = 100)
    private String ciudad;

    /** Precio base por persona en pesos colombianos */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    /** Categoria: PLAYA, MONTANA, CIUDAD, CULTURAL, AVENTURA, ECOTURISMO */
    @Column(nullable = false, length = 50)
    private String categoria;

    /** URL de la imagen representativa del destino */
    @Column(name = "imagen_url", length = 255)
    private String imagenUrl;

    /** Indica si el destino esta disponible para reservas */
    @Column(nullable = false)
    private Boolean activo = true;

    /** Fecha de registro automatica */
    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;

    /** Se ejecuta antes de guardar - asigna fecha automaticamente */
    @PrePersist
    protected void onCreate() {
        this.fechaRegistro = LocalDateTime.now();
        if (this.activo == null) this.activo = true;
    }

    // Constructor vacio requerido por JPA
    public Destino() {}

    // Getters
    public Long getId()                  { return id; }
    public String getNombre()            { return nombre; }
    public String getDescripcion()       { return descripcion; }
    public String getPais()              { return pais; }
    public String getCiudad()            { return ciudad; }
    public BigDecimal getPrecio()        { return precio; }
    public String getCategoria()         { return categoria; }
    public String getImagenUrl()         { return imagenUrl; }
    public Boolean getActivo()           { return activo; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    // Setters
    public void setId(Long id)                       { this.id = id; }
    public void setNombre(String nombre)             { this.nombre = nombre; }
    public void setDescripcion(String descripcion)   { this.descripcion = descripcion; }
    public void setPais(String pais)                 { this.pais = pais; }
    public void setCiudad(String ciudad)             { this.ciudad = ciudad; }
    public void setPrecio(BigDecimal precio)         { this.precio = precio; }
    public void setCategoria(String categoria)       { this.categoria = categoria; }
    public void setImagenUrl(String imagenUrl)       { this.imagenUrl = imagenUrl; }
    public void setActivo(Boolean activo)            { this.activo = activo; }
    public void setFechaRegistro(LocalDateTime f)    { this.fechaRegistro = f; }
}
