package com.designaciones.webdesignaciones.dto.get;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetEstadisticasArbitroDetalleDTO {
    private Long idArbitro;
    private String nombreCompleto;
    private int totalDesignaciones;
    private int totalPartidosDirigidos;
    private BigDecimal totalMontoPercibido;
    private Map<String, Integer> designacionesPorEstado;
    private Page<CanchaEstadisticaDTO> estadisticasCanchas;
    private Map<String, Integer> designacionesPorCategoria;
    private double promedioPartidosPorDesignacion;
    private int totalCanchasDistintas;
    private CanchaEstadisticaDTO canchaMasFrecuente;
}