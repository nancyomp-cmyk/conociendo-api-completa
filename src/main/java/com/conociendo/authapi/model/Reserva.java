package com.conociendo.authapi.model;

// =====================================================
// Archivo: Reserva.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Entidad que representa una reserva turistica
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA que mapea la tabla 'reservas' en MySQL.
 * Representa una reserva turistica realizada por un usuario.
 * Estados posibles: PENDIENTE, CONFIRMADA, COMPLETADA, CANCELADA
 */
@Entity
@Table(name = "reservas")
public class Reserva {

    /** Identificador unico de la reserva */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Codigo unico de referencia (ej: RES-1234567890) */
    @Column(name = "codigo_reserva", unique = true, length = 30)
    private String codigoReserva;

    /** Email del usuario que realizo la reserva */
    @Column(name = "email_usuario", nullable = false, length = 120)
    private String emailUsuario;

    /** Nombre del usuario que realizo la reserva */
    @Column(name = "nombre_usuario", nullable = false, length = 100)
    private String nombreUsuario;

    /**
     * Destino al que corresponde la reserva.
     * ManyToOne: muchas reservas pueden apuntar al mismo destino.
     * EAGER: carga el destino junto con la reserva.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_destino", nullable = false)
    private Destino destino;

    /** Fecha programada para el viaje */
    @Column(name = "fecha_viaje", nullable = false)
    private LocalDate fechaViaje;

    /** Numero de personas que viajaran */
    @Column(name = "cantidad_personas", nullable = false)
    private Integer cantidadPersonas;

    /** Valor total calculado (precio destino x personas) */
    @Column(name = "valor_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal valorTotal;

    /** Estado actual: PENDIENTE, CONFIRMADA, COMPLETADA, CANCELADA */
    @Column(nullable = false, length = 20)
    private String estado = "PENDIENTE";

    /** Requerimientos especiales del cliente */
    @Column(length = 500)
    private String observaciones;

    /** Fecha y hora de creacion de la reserva */
    @Column(name = "fecha_reserva", updatable = false)
    private LocalDateTime fechaReserva;

    /** Se ejecuta antes de guardar - asigna valores automaticos */
    @PrePersist
    protected void onCreate() {
        this.fechaReserva = LocalDateTime.now();
        this.codigoReserva = "RES-" + System.currentTimeMillis();
        if (this.estado == null) this.estado = "PENDIENTE";
        // Calcular valor total automaticamente
        if (this.destino != null && this.cantidadPersonas != null) {
            this.valorTotal = this.destino.getPrecio()
                .multiply(BigDecimal.valueOf(this.cantidadPersonas));
        }
    }

    // Constructor vacio requerido por JPA
    public Reserva() {}

    // Getters
    public Long getId()                     { return id; }
    public String getCodigoReserva()        { return codigoReserva; }
    public String getEmailUsuario()         { return emailUsuario; }
    public String getNombreUsuario()        { return nombreUsuario; }
    public Destino getDestino()             { return destino; }
    public LocalDate getFechaViaje()        { return fechaViaje; }
    public Integer getCantidadPersonas()    { return cantidadPersonas; }
    public BigDecimal getValorTotal()       { return valorTotal; }
    public String getEstado()               { return estado; }
    public String getObservaciones()        { return observaciones; }
    public LocalDateTime getFechaReserva()  { return fechaReserva; }

    // Setters
    public void setId(Long id)                          { this.id = id; }
    public void setCodigoReserva(String c)              { this.codigoReserva = c; }
    public void setEmailUsuario(String e)               { this.emailUsuario = e; }
    public void setNombreUsuario(String n)              { this.nombreUsuario = n; }
    public void setDestino(Destino d)                   { this.destino = d; }
    public void setFechaViaje(LocalDate f)              { this.fechaViaje = f; }
    public void setCantidadPersonas(Integer c)          { this.cantidadPersonas = c; }
    public void setValorTotal(BigDecimal v)             { this.valorTotal = v; }
    public void setEstado(String e)                     { this.estado = e; }
    public void setObservaciones(String o)              { this.observaciones = o; }
    public void setFechaReserva(LocalDateTime f)        { this.fechaReserva = f; }
}