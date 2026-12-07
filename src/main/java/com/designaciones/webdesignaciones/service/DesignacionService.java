package com.designaciones.webdesignaciones.service;


import com.designaciones.webdesignaciones.dto.get.*;
import com.designaciones.webdesignaciones.dto.post.DesignacionDTO;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface DesignacionService {
    GetDesignacionDTO crearDesignacion(DesignacionDTO designacionDTO);

    GetDesignacionDTO asignarArbitroADesignacion(Long idDesignacion, Long idArbitro);

    GetDesignacionDTO forzarAsignarArbitroADesignacion(Long idDesignacion, Long idArbitro);

    // Asignación automática de árbitros para una designación usando árbitros activos

    Page<GetDesignacionDTO> obtenerPorEstado(int estado, int page, int size);

    GetDesignacionDTO quitarArbitroDeDesignacion(Long idDesignacion, Long idArbitro);

    void eliminarDesignacion(Long idDesignacion);

    GetDesignacionDTO finalizarDesignacion(Long idDesignacion, String detalle);

    List<GetDesignacionDTO> buscarPorFechas(LocalDateTime inicio, LocalDateTime fin);

    List<GetDesignacionDTO> obtenerPorFecha(LocalDate fecha);

    GetDesignacionDTO actualizarDesignacion(Long idDesignacion, DesignacionDTO designacionDTO);

    GetDesignacionDTO designarListaArbitrosADesignacion(Long idDesignacion, List<Long> idsArbitros);

    GetDesignacionDTO cambiarEstadoDesignacion(Long idDesignacion, String detalle);

    GetDesignacionDTO aceptarDesignacion(Long idDesignacion);

    GetDesignacionDTO reprogramarDesignacion(Long idDesignacion);
    GetDesignacionDTO reprogramarDesignacion(Long idDesignacion, LocalDateTime nuevaFecha, String motivo);
    GetDesignacionDTO suspenderDesignacion(Long idDesignacion, String motivo);
    GetDesignacionDTO reemplazarArbitroEnDesignacion(Long idDesignacion, Long idArbitroActual, Long idArbitroNuevo, String motivo);
    List<GetHistorialEstadoDTO> obtenerHistorialEstados(Long idDesignacion);
    List<GetHistorialArbitroDTO> obtenerHistorialArbitros(Long idDesignacion);

    List<GetDesignacionDTO> obtenerPorMes(int mes, int anio);

    GetEstadisticasDesignacionesDTO obtenerEstadisticas(LocalDateTime inicio, LocalDateTime fin);
    GetEstadisticasDesignacionesDTO obtenerEstadisticas(LocalDateTime inicio, LocalDateTime fin, String orden);

    GetEstadisticasArbitroDetalleDTO obtenerEstadisticasArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin);
    GetEstadisticasArbitroDetalleDTO obtenerEstadisticasArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin, String orden);
    GetEstadisticasArbitroDetalleDTO obtenerEstadisticasArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin, String orden, int page, int size);
    GetEstadisticasArbitroDetalleDTO obtenerEstadisticasArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin, Integer estado, String orden, int page, int size);
    GetEstadisticasArbitroDetalleDTO obtenerEstadisticasArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin, Integer estado, List<Long> idsCanchas, String orden, int page, int size);
    Page<CanchaEstadisticaDTO> obtenerEstadisticasCanchasPorArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin, Integer estado, String sortBy, int page, int size);
    Page<CanchaEstadisticaDTO> obtenerEstadisticasCanchasPorArbitro(Long idArbitro, LocalDateTime inicio, LocalDateTime fin, Integer estado, List<Long> idsCanchas, String sortBy, int page, int size);

    GetComparacionEstadisticasArbitrosDTO obtenerEstadisticasComparativas(List<Long> idsArbitros, int mesInicio, int mesFin);

    GetDesignacionDTO asignarArbitroHistoricoADesignacion(Long idDesignacion, Long idArbitro);

    List<GetDesignacionDTO> obtenerUltimasDesignaciones();

    GetDesignacionDTO obtenerPorId(Long idDesignacion);

    String sincronizarArancel(Long idDesignacion);
}
