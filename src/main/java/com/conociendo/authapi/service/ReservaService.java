package com.conociendo.authapi.service;

// =====================================================
// Archivo: ReservaService.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Logica de negocio para gestion de reservas
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import com.conociendo.authapi.dto.ReservaRequest;
import com.conociendo.authapi.model.Destino;
import com.conociendo.authapi.model.Reserva;
import com.conociendo.authapi.repository.DestinoRepository;
import com.conociendo.authapi.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la logica de negocio para reservas turisticas.
 * Gestiona el ciclo de vida: PENDIENTE → CONFIRMADA → COMPLETADA / CANCELADA
 */
@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private DestinoRepository destinoRepository;

    /**
     * Lista todas las reservas del sistema ordenadas por fecha.
     * @return lista de todas las reservas
     */
    public List<Reserva> listarTodas() {
        return reservaRepository.findAllByOrderByFechaReservaDesc();
    }

    /**
     * Busca una reserva por su ID.
     * @param id identificador de la reserva
     * @return Optional con la reserva o vacio si no existe
     */
    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }

    /**
     * Lista todas las reservas de un usuario especifico.
     * @param email email del usuario
     * @return lista de reservas del usuario
     */
    public List<Reserva> listarPorUsuario(String email) {
        return reservaRepository.findByEmailUsuario(email);
    }

    /**
     * Crea una nueva reserva turistica.
     * Valida que el destino exista y este activo.
     * Calcula el valor total automaticamente.
     *
     * @param request datos de la reserva
     * @return la reserva guardada con codigo generado
     * @throws RuntimeException si el destino no existe o no esta activo
     */
    public Reserva crear(ReservaRequest request) {
        // Buscar el destino en la base de datos
        Destino destino = destinoRepository.findById(request.getIdDestino())
                .orElseThrow(() -> new RuntimeException(
                    "Destino no encontrado con ID: " + request.getIdDestino()));

        // Verificar que el destino este activo
        if (!destino.getActivo()) {
            throw new RuntimeException(
                "El destino '" + destino.getNombre()
                + "' no esta disponible para reservas.");
        }

        // Crear la reserva
        Reserva reserva = new Reserva();
        reserva.setEmailUsuario(request.getEmailUsuario());
        reserva.setNombreUsuario(request.getNombreUsuario());
        reserva.setDestino(destino);
        reserva.setFechaViaje(request.getFechaViaje());
        reserva.setCantidadPersonas(request.getCantidadPersonas());
        reserva.setObservaciones(request.getObservaciones());
        reserva.setEstado("PENDIENTE");

        // Calcular valor total: precio por persona x cantidad personas
        BigDecimal total = destino.getPrecio()
                .multiply(BigDecimal.valueOf(request.getCantidadPersonas()));
        reserva.setValorTotal(total);

        return reservaRepository.save(reserva);
    }

    /**
     * Actualiza el estado de una reserva.
     * Estados validos: PENDIENTE, CONFIRMADA, COMPLETADA, CANCELADA
     *
     * @param id     identificador de la reserva
     * @param estado nuevo estado a asignar
     * @return la reserva con el estado actualizado
     * @throws RuntimeException si la reserva no existe o el estado es invalido
     */
    public Reserva actualizarEstado(Long id, String estado) {
        // Validar que el estado sea uno de los permitidos
        List<String> estadosValidos = List.of(
                "PENDIENTE", "CONFIRMADA", "COMPLETADA", "CANCELADA");

        if (!estadosValidos.contains(estado.toUpperCase())) {
            throw new RuntimeException(
                "Estado no valido. Use: PENDIENTE, CONFIRMADA, COMPLETADA o CANCELADA");
        }

        // Buscar la reserva
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                    "Reserva no encontrada con ID: " + id));

        // No se puede cambiar una reserva ya completada
        if ("COMPLETADA".equals(reserva.getEstado())) {
            throw new RuntimeException(
                "No se puede modificar una reserva COMPLETADA.");
        }

        reserva.setEstado(estado.toUpperCase());
        return reservaRepository.save(reserva);
    }

    /**
     * Cancela una reserva (cambia su estado a CANCELADA).
     * @param id identificador de la reserva a cancelar
     * @return la reserva cancelada
     */
    public Reserva cancelar(Long id) {
        return actualizarEstado(id, "CANCELADA");
    }

    /**
     * Elimina fisicamente una reserva de la base de datos.
     * Solo se permite eliminar reservas CANCELADAS.
     * @param id identificador de la reserva
     */
    public void eliminar(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                    "Reserva no encontrada con ID: " + id));

        if (!"CANCELADA".equals(reserva.getEstado())) {
            throw new RuntimeException(
                "Solo se pueden eliminar reservas en estado CANCELADA.");
        }

        reservaRepository.deleteById(id);
    }
}