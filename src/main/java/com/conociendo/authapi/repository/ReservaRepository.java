package com.conociendo.authapi.repository;

// =====================================================
// Archivo: ReservaRepository.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Repositorio JPA para acceso a la tabla reservas
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import com.conociendo.authapi.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para la entidad Reserva.
 */
@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    /**
     * Obtiene todas las reservas de un usuario por su email.
     * SQL: SELECT * FROM reservas WHERE email_usuario = ?
     */
    List<Reserva> findByEmailUsuario(String emailUsuario);

    /**
     * Obtiene todas las reservas de un destino especifico.
     * SQL: SELECT * FROM reservas WHERE id_destino = ?
     */
    List<Reserva> findByDestinoId(Long destinoId);

    /**
     * Busca una reserva por su codigo unico de referencia.
     * SQL: SELECT * FROM reservas WHERE codigo_reserva = ?
     */
    Optional<Reserva> findByCodigoReserva(String codigoReserva);

    /**
     * Filtra reservas por estado.
     * SQL: SELECT * FROM reservas WHERE estado = ?
     */
    List<Reserva> findByEstado(String estado);

    /**
     * Lista todas las reservas ordenadas de mas reciente a mas antigua.
     */
    List<Reserva> findAllByOrderByFechaReservaDesc();
}