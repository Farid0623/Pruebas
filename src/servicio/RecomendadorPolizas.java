package servicio;

import modelo.Cliente;
import modelo.Poliza;
import modelo.TipoPoliza;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * FUNCIONALIDAD 2: Motor de Recomendaciones de Pólizas
 *
 * Recomienda pólizas del catálogo considerando el perfil del cliente.
 * Calcula un score simple y devuelve las N mejores.
 */
public class RecomendadorPolizas {

    /**
     * Representa una recomendación con su score.
     */
    public record Recomendacion(Poliza poliza, double score, String explicacion) {}

    /**
     * Genera recomendaciones para un cliente a partir de un catálogo.
     * - Filtra pólizas incompatibles con el presupuesto
     * - Asigna un score por ajuste de tipo, presupuesto y dependientes
     * - Devuelve las topN ordenadas descendentemente por score
     */
    public List<Recomendacion> recomendar(Cliente cliente, List<Poliza> catalogo, int topN) {
        Objects.requireNonNull(cliente, "cliente no puede ser null");
        Objects.requireNonNull(catalogo, "catalogo no puede ser null");
        if (topN <= 0) return List.of();

        List<Recomendacion> scored = new ArrayList<>();
        for (Poliza poliza : catalogo) {
            double primaEstim = estimarPrimaParaPoliza(cliente, poliza);
            if (primaEstim > cliente.getPresupuestoMensual() * 1.2) {
                // demasiado cara respecto al presupuesto (+20%)
                continue;
            }
            double score = 0.0;
            StringBuilder explicacion = new StringBuilder();

            // Preferencias por tipo basadas en edad y dependientes
            if (poliza.getTipo() == TipoPoliza.SALUD && cliente.getDependientes() > 0) {
                score += 30; explicacion.append("Salud + dependientes; ");
            }
            if (poliza.getTipo() == TipoPoliza.VIDA && cliente.getEdad() >= 25 && cliente.getEdad() <= 50) {
                score += 25; explicacion.append("Vida para 25-50; ");
            }
            if (poliza.getTipo() == TipoPoliza.AUTO && cliente.getEdad() >= 18) {
                score += 10; explicacion.append("Auto común; ");
            }

            // Ajuste por presupuesto: más puntos si queda por debajo del presupuesto
            double ratioPresupuesto = primaEstim / Math.max(1.0, cliente.getPresupuestoMensual());
            if (ratioPresupuesto <= 0.7) { score += 20; explicacion.append("Económica; "); }
            else if (ratioPresupuesto <= 1.0) { score += 10; explicacion.append("Dentro de presupuesto; "); }

            // Historial limpio favorece VIDA y SALUD
            if (cliente.tieneHistorialLimpio() && (poliza.getTipo() == TipoPoliza.VIDA || poliza.getTipo() == TipoPoliza.SALUD)) {
                score += 10; explicacion.append("Historial limpio; ");
            }

            scored.add(new Recomendacion(poliza, score, explicacion.toString().trim()));
        }

        return scored.stream()
                .sorted(Comparator.comparingDouble(Recomendacion::score).reversed())
                .limit(topN)
                .collect(Collectors.toList());
    }

    // Estimación simple reutilizando la CalculadoraPrimas para coherencia.
    private double estimarPrimaParaPoliza(Cliente cliente, Poliza poliza) {
        CalculadoraPrimas calc = new CalculadoraPrimas();
        return calc.calcularPrima(cliente, poliza.getTipo());
    }
}
