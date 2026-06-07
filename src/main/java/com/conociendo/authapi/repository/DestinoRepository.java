package com.conociendo.authapi.repository;

// =====================================================
// Archivo: DestinoRepository.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Repositorio JPA para acceso a la tabla destinos
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import com.conociendo.authapi.model.Destino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repositorio Spring Data JPA para la entidad Destino.
 * Spring genera automaticamente todos los metodos de consulta.
 */
@Repository
public interface DestinoRepository extends JpaRepository<Destino, Long> {

    /**
     * Obtiene solo los destinos activos (visibles para usuarios).
     * SQL generado: SELECT * FROM destinos WHERE activo = true
     */
    List<Destino> findByActivoTrue();

    /**
     * Busca destinos por categoria (PLAYA, MONTANA, CULTURAL, etc.)
     * SQL generado: SELECT * FROM destinos WHERE categoria = ?
     */
    List<Destino> findByCategoria(String categoria);

    /**
     * Busca destinos por pais.
     * SQL generado: SELECT * FROM destinos WHERE pais = ?
     */
    List<Destino> findByPaisIgnoreCase(String pais);

    /**
     * Verifica si ya existe un destino con ese nombre en esa ciudad.
     * Evita duplicados al crear destinos.
     */
    boolean existsByNombreIgnoreCaseAndCiudadIgnoreCase(
            String nombre, String ciudad);
}