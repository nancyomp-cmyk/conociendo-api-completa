package com.conociendo.authapi.dto;

// =====================================================
// Archivo: DestinoRequest.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: DTO para crear o actualizar un destino turistico
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * DTO que recibe los datos para crear o actualizar un destino.
 * El cliente envia este JSON:
 * {
 *   "nombre": "Tayrona",
 *   "descripcion": "Parque natural...",
 *   "pais": "Colombia",
 *   "ciudad": "Santa Marta",
 *   "precio": 620000,
 *   "categoria": "ECOTURISMO"
 * }
 */
public class DestinoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @NotBlank(message = "El pais es obligatorio")
    private String pais;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private BigDecimal precio;

    @NotBlank(message = "La categoria es obligatoria")
    private String categoria;

    private String imagenUrl;

    // Constructor vacio
    public DestinoRequest() {}

    // Getters
    public String getNombre()      { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getPais()        { return pais; }
    public String getCiudad()      { return ciudad; }
    public BigDecimal getPrecio()  { return precio; }
    public String getCategoria()   { return categoria; }
    public String getImagenUrl()   { return imagenUrl; }

    // Setters
    public void setNombre(String n)       { this.nombre = n; }
    public void setDescripcion(String d)  { this.descripcion = d; }
    public void setPais(String p)         { this.pais = p; }
    public void setCiudad(String c)       { this.ciudad = c; }
    public void setPrecio(BigDecimal p)   { this.precio = p; }
    public void setCategoria(String c)    { this.categoria = c; }
    public void setImagenUrl(String i)    { this.imagenUrl = i; }
}
