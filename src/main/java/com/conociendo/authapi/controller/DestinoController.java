package com.conociendo.authapi.controller;

// =====================================================
// Archivo: DestinoController.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Controlador REST para gestion de destinos turisticos
// Evidencia: GA7-220501096-AA5-EV03
//
// ENDPOINTS:
//   GET    /api/destinos        → Listar todos los destinos
//   GET    /api/destinos/{id}   → Ver un destino
//   POST   /api/destinos        → Crear destino
//   PUT    /api/destinos/{id}   → Actualizar destino
//   DELETE /api/destinos/{id}   → Eliminar destino
// =====================================================

import com.conociendo.authapi.dto.DestinoRequest;
import com.conociendo.authapi.model.Destino;
import com.conociendo.authapi.service.DestinoService;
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
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para el modulo de Destinos de Conociendo.com.
 * Expone operaciones CRUD completas sobre los destinos turisticos.
 */
@RestController
@RequestMapping("/destinos")
@CrossOrigin(origins = "*")
public class DestinoController {

    @Autowired
    private DestinoService destinoService;

    // =====================================================
    // GET /api/destinos
    // Lista todos los destinos disponibles
    // =====================================================

    /**
     * Lista todos los destinos activos del sistema.
     * No requiere autenticacion - es publico para todos los usuarios.
     *
     * @return lista de destinos en formato JSON con HTTP 200
     */
    @GetMapping
    public ResponseEntity<List<Destino>> listar() {
        List<Destino> destinos = destinoService.listarActivos();
        return ResponseEntity.ok(destinos);
    }

    // =====================================================
    // GET /api/destinos/{id}
    // Obtiene un destino especifico por su ID
    // =====================================================

    /**
     * Retorna los datos de un destino especifico.
     *
     * @param id identificador del destino en la URL
     * @return destino encontrado (HTTP 200) o error (HTTP 404)
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return destinoService.buscarPorId(id)
                .map(destino -> ResponseEntity.ok((Object) destino))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(respuestaError("Destino no encontrado con ID: " + id)));
    }

    // =====================================================
    // POST /api/destinos
    // Crea un nuevo destino turistico
    // =====================================================

    /**
     * Crea un nuevo destino en el sistema.
     *
     * El cliente envia:
     * { "nombre": "Tayrona", "descripcion": "...", "pais": "Colombia",
     *   "ciudad": "Santa Marta", "precio": 620000, "categoria": "ECOTURISMO" }
     *
     * @param request datos del nuevo destino validados con @Valid
     * @return destino creado (HTTP 201) o error (HTTP 400)
     */
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody DestinoRequest request) {
        try {
            Destino destino = destinoService.crear(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(destino);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(respuestaError(e.getMessage()));
        }
    }

    // =====================================================
    // PUT /api/destinos/{id}
    // Actualiza un destino existente
    // =====================================================

    /**
     * Actualiza los datos de un destino existente.
     *
     * @param id      identificador del destino a actualizar
     * @param request datos actualizados
     * @return destino actualizado (HTTP 200) o error (HTTP 404)
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DestinoRequest request) {
        try {
            Destino destino = destinoService.actualizar(id, request);
            return ResponseEntity.ok(destino);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(respuestaError(e.getMessage()));
        }
    }

    // =====================================================
    // DELETE /api/destinos/{id}
    // Elimina un destino del sistema
    // =====================================================

    /**
     * Elimina un destino del sistema.
     *
     * @param id identificador del destino a eliminar
     * @return mensaje de exito (HTTP 200) o error (HTTP 404)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            destinoService.eliminar(id);
            Map<String, String> resp = new HashMap<>();
            resp.put("mensaje", "Destino eliminado correctamente.");
            return ResponseEntity.ok(resp);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(respuestaError(e.getMessage()));
        }
    }

    /** Metodo auxiliar para construir respuestas de error en JSON */
    private Map<String, String> respuestaError(String mensaje) {
        Map<String, String> error = new HashMap<>();
        error.put("error", mensaje);
        return error;
    }
}