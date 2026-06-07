package com.conociendo.authapi.service;

// =====================================================
// Archivo: DestinoService.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Logica de negocio para gestion de destinos
// Evidencia: GA7-220501096-AA5-EV03
// =====================================================

import com.conociendo.authapi.dto.DestinoRequest;
import com.conociendo.authapi.model.Destino;
import com.conociendo.authapi.repository.DestinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la logica de negocio para destinos turisticos.
 * Operaciones: listar, buscar, crear, actualizar, eliminar.
 */
@Service
public class DestinoService {

    /** Repositorio para acceder a la tabla destinos en MySQL */
    @Autowired
    private DestinoRepository destinoRepository;

    /**
     * Retorna la lista de TODOS los destinos (activos e inactivos).
     * Uso exclusivo del administrador.
     * @return lista completa de destinos
     */
    public List<Destino> listarTodos() {
        return destinoRepository.findAll();
    }

    /**
     * Retorna solo los destinos activos.
     * Los usuarios finales solo ven destinos disponibles.
     * @return lista de destinos con activo = true
     */
    public List<Destino> listarActivos() {
        return destinoRepository.findByActivoTrue();
    }

    /**
     * Busca un destino por su ID.
     * @param id identificador del destino
     * @return Optional con el destino o vacio si no existe
     */
    public Optional<Destino> buscarPorId(Long id) {
        return destinoRepository.findById(id);
    }

    /**
     * Crea un nuevo destino turistico.
     * Valida que no exista un destino con el mismo nombre en la misma ciudad.
     * @param request datos del nuevo destino
     * @return el destino guardado con ID generado
     * @throws RuntimeException si ya existe un destino duplicado
     */
    public Destino crear(DestinoRequest request) {
        // Verificar que no exista duplicado
        if (destinoRepository.existsByNombreIgnoreCaseAndCiudadIgnoreCase(
                request.getNombre(), request.getCiudad())) {
            throw new RuntimeException(
                "Ya existe un destino llamado '" + request.getNombre()
                + "' en la ciudad '" + request.getCiudad() + "'.");
        }

        // Construir el objeto Destino con los datos del request
        Destino destino = new Destino();
        destino.setNombre(request.getNombre());
        destino.setDescripcion(request.getDescripcion());
        destino.setPais(request.getPais());
        destino.setCiudad(request.getCiudad());
        destino.setPrecio(request.getPrecio());
        destino.setCategoria(request.getCategoria());
        destino.setImagenUrl(request.getImagenUrl());
        destino.setActivo(true);

        return destinoRepository.save(destino);
    }

    /**
     * Actualiza los datos de un destino existente.
     * @param id  identificador del destino a actualizar
     * @param request datos actualizados
     * @return el destino con los datos actualizados
     * @throws RuntimeException si el destino no existe
     */
    public Destino actualizar(Long id, DestinoRequest request) {
        // Verificar que el destino existe
        Destino destino = destinoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                    "Destino no encontrado con ID: " + id));

        // Actualizar los campos
        destino.setNombre(request.getNombre());
        destino.setDescripcion(request.getDescripcion());
        destino.setPais(request.getPais());
        destino.setCiudad(request.getCiudad());
        destino.setPrecio(request.getPrecio());
        destino.setCategoria(request.getCategoria());
        destino.setImagenUrl(request.getImagenUrl());

        return destinoRepository.save(destino);
    }

    /**
     * Elimina fisicamente un destino de la base de datos.
     * @param id identificador del destino a eliminar
     * @throws RuntimeException si el destino no existe
     */
    public void eliminar(Long id) {
        if (!destinoRepository.existsById(id)) {
            throw new RuntimeException("Destino no encontrado con ID: " + id);
        }
        destinoRepository.deleteById(id);
    }
}