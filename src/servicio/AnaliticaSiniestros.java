package servicio;

import modelo.Siniestro;
import modelo.TipoSiniestro;

import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

/**
 * FUNCIONALIDAD 4: Análisis de Siniestralidad
 *
 * Calcula estadísticas básicas a partir de siniestros.
 */
public class AnaliticaSiniestros {

    public static class Resumen {
        public final Map<TipoSiniestro, Long> conteoPorTipo;
        public final Map<Month, Long> conteoPorMes;
        public final double montoPromedio;

        public Resumen(Map<TipoSiniestro, Long> conteoPorTipo, Map<Month, Long> conteoPorMes, double montoPromedio) {
            this.conteoPorTipo = conteoPorTipo;
            this.conteoPorMes = conteoPorMes;
            this.montoPromedio = montoPromedio;
        }
    }

    /**
     * Calcula un resumen estadístico.
     */
    public Resumen calcularResumen(List<Siniestro> siniestros) {
        if (siniestros == null || siniestros.isEmpty()) {
            return new Resumen(Collections.emptyMap(), Collections.emptyMap(), 0.0);
        }

        Map<TipoSiniestro, Long> porTipo = siniestros.stream()
                .collect(Collectors.groupingBy(Siniestro::getTipo, Collectors.counting()));

        Map<Month, Long> porMes = siniestros.stream()
                .collect(Collectors.groupingBy(s -> s.getFechaOcurrencia().getMonth(), Collectors.counting()));

        double promedio = siniestros.stream().mapToDouble(Siniestro::getMontoReclamado).average().orElse(0.0);

        return new Resumen(porTipo, porMes, Math.round(promedio * 100.0) / 100.0);
    }
}
