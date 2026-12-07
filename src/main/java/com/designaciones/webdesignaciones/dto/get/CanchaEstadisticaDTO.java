package com.designaciones.webdesignaciones.dto.get;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CanchaEstadisticaDTO {
    private Long idCancha;
    private String nombreCancha;
    private String detalleDesignacion;
    private int totalDesignaciones;
    private int totalPartidos;
    private int totalDesignacionesFinalizadas;
    private Map<String, Integer> designacionesPorEstado;
    private Map<String, Integer> partidosPorCategoriaArbitro;
    private LocalDateTime ultimaFechaDesignacion;
    private LocalDateTime primeraFechaDesignacion;
}
