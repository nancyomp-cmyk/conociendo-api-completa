package com.conociendo.authapi.dto;

// =====================================================
// Archivo: ReservaRequest.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: DTO para crear una nueva reserva turistica
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * DTO que recibe los datos para crear una reserva.
 * El cliente envia este JSON:
 * {
 *   "emailUsuario": "nancy@email.com",
 *   "nombreUsuario": "Nancy Mosquera",
 *   "idDestino": 1,
 *   "fechaViaje": "2026-12-15",
 *   "cantidadPersonas": 2,
 *   "observaciones": "Sin observaciones"
 * }
 */
public class ReservaRequest {

    @NotBlank(message = "El email del usuario es obligatorio")
    @Email(message = "El formato del email no es valido")
    private String emailUsuario;

    @NotBlank(message = "El nombre del usuario es obligatorio")
    private String nombreUsuario;

    @NotNull(message = "El ID del destino es obligatorio")
    private Long idDestino;

    @NotNull(message = "La fecha de viaje es obligatoria")
    private LocalDate fechaViaje;

    @NotNull(message = "La cantidad de personas es obligatoria")
    @Min(value = 1, message = "Debe haber al menos 1 persona")
    @Max(value = 20, message = "Maximo 20 personas por reserva")
    private Integer cantidadPersonas;

    private String observaciones;

    // Constructor vacio
    public ReservaRequest() {}

    // Getters
    public String getEmailUsuario()     { return emailUsuario; }
    public String getNombreUsuario()    { return nombreUsuario; }
    public Long getIdDestino()          { return idDestino; }
    public LocalDate getFechaViaje()    { return fechaViaje; }
    public Integer getCantidadPersonas(){ return cantidadPersonas; }
    public String getObservaciones()    { return observaciones; }

    // Setters
    public void setEmailUsuario(String e)      { this.emailUsuario = e; }
    public void setNombreUsuario(String n)     { this.nombreUsuario = n; }
    public void setIdDestino(Long i)           { this.idDestino = i; }
    public void setFechaViaje(LocalDate f)     { this.fechaViaje = f; }
    public void setCantidadPersonas(Integer c) { this.cantidadPersonas = c; }
    public void setObservaciones(String o)     { this.observaciones = o; }
}