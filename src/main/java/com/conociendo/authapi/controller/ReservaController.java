package com.conociendo.authapi.controller;

// =====================================================
// Archivo: ReservaController.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Controlador REST para gestion de reservas turisticas
// Evidencia: GA7-220501096-AA5-EV03
//
// ENDPOINTS:
//   GET    /api/reservas                  → Listar todas las reservas
//   GET    /api/reservas/{id}             → Ver una reserva
//   GET    /api/reservas/usuario/{email}  → Reservas de un usuario
//   POST   /api/reservas                  → Crear reserva
//   PUT    /api/reservas/{id}/estado      → Actualizar estado
//   DELETE /api/reservas/{id}             → Eliminar reserva
// =====================================================

import com.conociendo.authapi.dto.ReservaRequest;
import com.conociendo.authapi.model.Reserva;
import com.conociendo.authapi.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para el modulo de Reservas de Conociendo.com.
 */
@RestController
@RequestMapping("/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // GET /api/reservas
    /**
     * Lista todas las reservas del sistema.
     * @return lista de reservas ordenada por fecha
     */
    @GetMapping
    public ResponseEntity<List<Reserva>> listar() {
        return ResponseEntity.ok(reservaService.listarTodas());
    }

    // GET /api/reservas/{id}
    /**
     * Obtiene una reserva especifica por su ID.
     * @param id identificador de la reserva
     * @return reserva encontrada o error 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return reservaService.buscarPorId(id)
                .map(r -> ResponseEntity.ok((Object) r))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(error("Reserva no encontrada con ID: " + id)));
    }

    // GET /api/reservas/usuario/{email}
    /**
     * Lista todas las reservas de un usuario especifico.
     * @param email correo del usuario
     * @return lista de reservas del usuario
     */
    @GetMapping("/usuario/{email}")
    public ResponseEntity<List<Reserva>> listarPorUsuario(
            @PathVariable String email) {
        return ResponseEntity.ok(reservaService.listarPorUsuario(email));
    }

    // POST /api/reservas
    /**
     * Crea una nueva reserva turistica.
     *
     * El cliente envia:
     * { "emailUsuario": "nancy@email.com", "nombreUsuario": "Nancy",
     *   "idDestino": 1, "fechaViaje": "2026-12-15",
     *   "cantidadPersonas": 2, "observaciones": "Sin mariscos" }
     *
     * @param request datos de la reserva
     * @return reserva creada con codigo generado (HTTP 201) o error (HTTP 400)
     */
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody ReservaRequest request) {
        try {
            Reserva reserva = reservaService.crear(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(reserva);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(error(e.getMessage()));
        }
    }

    // PUT /api/reservas/{id}/estado
    /**
     * Actualiza el estado de una reserva.
     * Estados validos: PENDIENTE, CONFIRMADA, COMPLETADA, CANCELADA
     *
     * Ejemplo: PUT /api/reservas/1/estado?estado=CONFIRMADA
     *
     * @param id     identificador de la reserva
     * @param estado nuevo estado a asignar
     * @return reserva con estado actualizado o error
     */
    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {
        try {
            Reserva reserva = reservaService.actualizarEstado(id, estado);
            return ResponseEntity.ok(reserva);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(error(e.getMessage()));
        }
    }

    // DELETE /api/reservas/{id}
    /**
     * Elimina una reserva del sistema.
     * Solo permite eliminar reservas en estado CANCELADA.
     *
     * @param id identificador de la reserva
     * @return mensaje de exito o error
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            reservaService.eliminar(id);
            Map<String, String> resp = new HashMap<>();
            resp.put("mensaje", "Reserva eliminada correctamente.");
            return ResponseEntity.ok(resp);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(error(e.getMessage()));
        }
    }

    /** Metodo auxiliar para construir respuestas de error */
    private Map<String, String> error(String mensaje) {
        Map<String, String> err = new HashMap<>();
        err.put("error", mensaje);
        return err;
    }
}