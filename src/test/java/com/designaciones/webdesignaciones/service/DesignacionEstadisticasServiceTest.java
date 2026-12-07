package com.designaciones.webdesignaciones.service;

import com.designaciones.webdesignaciones.dto.get.CanchaEstadisticaDTO;
import com.designaciones.webdesignaciones.dto.get.GetEstadisticasArbitroDetalleDTO;
import com.designaciones.webdesignaciones.enums.CategoriaArbitro;
import com.designaciones.webdesignaciones.model.Arbitro;
import com.designaciones.webdesignaciones.model.Cancha;
import com.designaciones.webdesignaciones.model.Designacion;
import com.designaciones.webdesignaciones.model.Designados;
import com.designaciones.webdesignaciones.repository.ArbitroRepository;
import com.designaciones.webdesignaciones.repository.DesignacionRepository;
import com.designaciones.webdesignaciones.repository.DesignadosRepository;
import com.designaciones.webdesignaciones.service.impl.DesignacionEstadisticasServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DesignacionEstadisticasServiceTest {

    @Mock
    private DesignacionRepository designacionRepository;

    @Mock
    private DesignadosRepository designadosRepository;

    @Mock
    private ArbitroRepository arbitroRepository;

    @InjectMocks
    private DesignacionEstadisticasServiceImpl estadisticasService;

    private Arbitro arbitro;
    private Cancha canchaA;
    private Cancha canchaB;
    private Designacion des1;
    private Designacion des2;
    private Designados d1;
    private Designados d2;

    @BeforeEach
    void setUp() {
        arbitro = Arbitro.builder()
                .idArbitro(1L)
                .nombre("Juan")
                .apellido("Perez")
                .build();

        canchaA = Cancha.builder().idCancha(10L).nombreCancha("Cancha Central").build();
        canchaB = Cancha.builder().idCancha(20L).nombreCancha("Cancha Auxiliar").build();

        des1 = Designacion.builder()
                .idDesignacion(100L)
                .cancha(canchaA)
                .cantidadPartidos(2)
                .estadoDesignacion(2) // Finalizada
                .fecha(LocalDateTime.of(2026, 3, 10, 15, 0))
                .build();

        des2 = Designacion.builder()
                .idDesignacion(200L)
                .cancha(canchaB)
                .cantidadPartidos(1)
                .estadoDesignacion(1) // Aceptada
                .fecha(LocalDateTime.of(2026, 3, 15, 10, 0))
                .build();

        d1 = Designados.builder()
                .idDesignados(1L)
                .arbitro(arbitro)
                .designacion(des1)
                .categoriaArbitro(CategoriaArbitro.PRINCIPAL_1)
                .partidosDirigidos(2)
                .montoPercibido(new BigDecimal("5000"))
                .build();

        d2 = Designados.builder()
                .idDesignados(2L)
                .arbitro(arbitro)
                .designacion(des2)
                .categoriaArbitro(CategoriaArbitro.ASISTENTE)
                .partidosDirigidos(1)
                .montoPercibido(new BigDecimal("3000"))
                .build();
    }

    @Test
    void testObtenerEstadisticasArbitro_HistoricoCompleto() {
        when(arbitroRepository.findById(1L)).thenReturn(Optional.of(arbitro));
        when(designadosRepository.findByArbitro_IdArbitroOrderByDesignacion_FechaDesc(1L))
                .thenReturn(List.of(d2, d1));

        GetEstadisticasArbitroDetalleDTO dto = estadisticasService.obtenerEstadisticasArbitro(1L, null, null, null, "DESC", 0, 10);

        assertNotNull(dto);
        assertEquals(1L, dto.getIdArbitro());
        assertEquals(2, dto.getTotalDesignaciones());
        // Solo des1 está finalizada (estado 2), así que totalPartidosDirigidos = 2
        assertEquals(2, dto.getTotalPartidosDirigidos());
        assertEquals(new BigDecimal("8000"), dto.getTotalMontoPercibido());
        assertEquals(2, dto.getTotalCanchasDistintas());
        assertEquals(1.0, dto.getPromedioPartidosPorDesignacion());

        // Cancha más frecuente por partidos
        assertNotNull(dto.getCanchaMasFrecuente());
        assertEquals(10L, dto.getCanchaMasFrecuente().getIdCancha());
        assertEquals("Cancha Central", dto.getCanchaMasFrecuente().getNombreCancha());
        assertEquals(2, dto.getCanchaMasFrecuente().getTotalPartidos());
        assertEquals(1, dto.getCanchaMasFrecuente().getDesignacionesPorEstado().get("Finalizada"));
    }

    @Test
    void testObtenerEstadisticasArbitro_FiltroPorEstado() {
        when(arbitroRepository.findById(1L)).thenReturn(Optional.of(arbitro));
        when(designadosRepository.findByArbitro_IdArbitroOrderByDesignacion_FechaDesc(1L))
                .thenReturn(List.of(d2, d1));

        // Filtrar solo estado 2 (Finalizada)
        GetEstadisticasArbitroDetalleDTO dto = estadisticasService.obtenerEstadisticasArbitro(1L, null, null, 2, "DESC", 0, 10);

        assertNotNull(dto);
        assertEquals(1, dto.getTotalDesignaciones());
        assertEquals(2, dto.getTotalPartidosDirigidos());
        assertEquals(new BigDecimal("5000"), dto.getTotalMontoPercibido());
        assertEquals(1, dto.getTotalCanchasDistintas());
    }

    @Test
    void testObtenerEstadisticasCanchasPorArbitro_OrdenadoPorPartidos() {
        when(arbitroRepository.findById(1L)).thenReturn(Optional.of(arbitro));
        when(designadosRepository.findByArbitro_IdArbitroOrderByDesignacion_FechaDesc(1L))
                .thenReturn(List.of(d2, d1));

        Page<CanchaEstadisticaDTO> canchas = estadisticasService.obtenerEstadisticasCanchasPorArbitro(1L, null, null, null, "partidos", 0, 10);

        assertNotNull(canchas);
        assertEquals(2, canchas.getTotalElements());
        // Cancha Central tiene 2 partidos, debe venir primera
        assertEquals(10L, canchas.getContent().get(0).getIdCancha());
        assertEquals(2, canchas.getContent().get(0).getTotalPartidos());
        // Cancha Auxiliar tiene 1 partido
        assertEquals(20L, canchas.getContent().get(1).getIdCancha());
        assertEquals(1, canchas.getContent().get(1).getTotalPartidos());
    }

    @Test
    void testObtenerEstadisticasArbitro_FiltroPorIdsCanchas() {
        when(arbitroRepository.findById(1L)).thenReturn(Optional.of(arbitro));
        when(designadosRepository.findByArbitro_IdArbitroOrderByDesignacion_FechaDesc(1L))
                .thenReturn(List.of(d2, d1));

        // Filtrar solo Cancha Auxiliar (id 20)
        GetEstadisticasArbitroDetalleDTO dto = estadisticasService.obtenerEstadisticasArbitro(
                1L, null, null, null, List.of(20L), "DESC", 0, 10);

        assertNotNull(dto);
        assertEquals(1, dto.getTotalDesignaciones());
        assertEquals(1, dto.getTotalCanchasDistintas());
        assertEquals(20L, dto.getCanchaMasFrecuente().getIdCancha());
        assertEquals("Cancha Auxiliar", dto.getCanchaMasFrecuente().getNombreCancha());
    }

    @Test
    void testCombinado_FechasEstadoYCanchas() {
        when(arbitroRepository.findById(1L)).thenReturn(Optional.of(arbitro));
        when(designadosRepository.findByArbitro_IdArbitroAndDesignacion_FechaBetweenOrderByDesignacion_FechaDesc(
                eq(1L), any(), any()))
                .thenReturn(List.of(d2, d1));

        LocalDateTime inicio = LocalDateTime.of(2026, 3, 1, 0, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 3, 31, 23, 59);

        // Cancha 10 y 20, estado 2 (Finalizada)
        GetEstadisticasArbitroDetalleDTO dto = estadisticasService.obtenerEstadisticasArbitro(
                1L, inicio, fin, 2, List.of(10L, 20L), "DESC", 0, 10);

        assertNotNull(dto);
        assertEquals(1, dto.getTotalDesignaciones());
        assertEquals(10L, dto.getCanchaMasFrecuente().getIdCancha());
        assertEquals(2, dto.getTotalPartidosDirigidos());
    }
}
