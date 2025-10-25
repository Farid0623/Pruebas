package servicio;

import modelo.Cliente;
import modelo.TipoPoliza;

/**
 * Servicio de cálculo de primas con algoritmo de evaluación de riesgo.
 * Calcula primas personalizadas basándose en múltiples factores del cliente.
 *
 * FUNCIONALIDAD 1: Calculadora de Primas con Algoritmo de Riesgo
 *
 * Esta clase implementa un algoritmo que considera:
 * - Edad del cliente
 * - Ocupación y nivel de riesgo
 * - Historial de siniestros
 * - Número de dependientes
 * - Tipo de póliza solicitada
 */
public class CalculadoraPrimas {

    // Primas base por tipo de póliza
    private static final double PRIMA_BASE_VIDA = 150.0;
    private static final double PRIMA_BASE_AUTO = 200.0;
    private static final double PRIMA_BASE_HOGAR = 100.0;
    private static final double PRIMA_BASE_SALUD = 250.0;
    private static final double PRIMA_BASE_VIAJE = 50.0;

    /**
     * Calcula la prima mensual personalizada para un cliente y tipo de póliza.
     *
     * @param cliente Cliente para el cual calcular la prima
     * @param tipoPoliza Tipo de póliza a cotizar
     * @return Prima mensual calculada en dólares
     */
    public double calcularPrima(Cliente cliente, TipoPoliza tipoPoliza) {
        double primaBase = obtenerPrimaBase(tipoPoliza);

        // Aplicar factores multiplicativos
        double factorEdad = calcularFactorEdad(cliente.getEdad());
        double factorOcupacion = calcularFactorOcupacion(cliente.getOcupacion());
        double factorHistorial = calcularFactorHistorial(cliente.getCantidadSiniestros());
        double factorDependientes = calcularFactorDependientes(cliente.getDependientes());

        // Calcular prima con todos los factores
        double prima = primaBase * factorEdad * factorOcupacion * factorHistorial * factorDependientes;

        // Aplicar descuentos si aplica
        prima = aplicarDescuentos(prima, cliente);

        // Redondear a 2 decimales y garantizar que no sea negativa
        return Math.max(Math.round(prima * 100.0) / 100.0, 0.0);
    }

    /**
     * Obtiene la prima base según el tipo de póliza.
     */
    private double obtenerPrimaBase(TipoPoliza tipo) {
        return switch (tipo) {
            case VIDA -> PRIMA_BASE_VIDA;
            case AUTO -> PRIMA_BASE_AUTO;
            case HOGAR -> PRIMA_BASE_HOGAR;
            case SALUD -> PRIMA_BASE_SALUD;
            case VIAJE -> PRIMA_BASE_VIAJE;
        };
    }

    /**
     * Calcula el factor multiplicador basado en la edad del cliente.
     */
    private double calcularFactorEdad(int edad) {
        if (edad < 25) return 1.30;
        if (edad <= 35) return 1.10;
        if (edad <= 50) return 1.00;
        if (edad <= 65) return 1.20;
        return 1.40;
    }

    /**
     * Calcula el factor multiplicador basado en la ocupación del cliente.
     */
    private double calcularFactorOcupacion(String ocupacion) {
        String ocupacionLower = ocupacion.toLowerCase();

        // Ocupaciones de alto riesgo
        if (ocupacionLower.contains("policia") ||
            ocupacionLower.contains("bombero") ||
            ocupacionLower.contains("construccion") ||
            ocupacionLower.contains("minero") ||
            ocupacionLower.contains("piloto")) {
            return 1.50;
        }

        // Ocupaciones de riesgo moderado
        if (ocupacionLower.contains("conductor") ||
            ocupacionLower.contains("mecanico") ||
            ocupacionLower.contains("electricista")) {
            return 1.20;
        }

        // Ocupaciones de bajo riesgo (oficina, educación, etc.)
        return 1.00;
    }

    /**
     * Calcula el factor basado en el historial de siniestros.
     * A mayor cantidad de siniestros, mayor el factor.
     */
    private double calcularFactorHistorial(int cantidadSiniestros) {
        if (cantidadSiniestros == 0) return 0.90; // 10% descuento por buen historial
        if (cantidadSiniestros == 1) return 1.00;
        if (cantidadSiniestros == 2) return 1.15;
        if (cantidadSiniestros == 3) return 1.30;
        return 1.50; // 4 o más siniestros
    }

    /**
     * Calcula el factor basado en el número de dependientes.
     */
    private double calcularFactorDependientes(int dependientes) {
        if (dependientes == 0) return 1.00;
        if (dependientes <= 2) return 1.05;
        return 1.10;
    }

    /**
     * Aplica descuentos especiales según características del cliente.
     */
    private double aplicarDescuentos(double prima, Cliente cliente) {
        double descuento = 0.0;

        // Descuento por historial limpio (sin siniestros)
        if (cliente.tieneHistorialLimpio()) {
            descuento += 0.05; // 5% descuento
        }

        // Descuento por múltiples pólizas
        if (cliente.getPolizas().size() >= 2) {
            descuento += 0.10; // 10% descuento adicional
        }

        return prima * (1.0 - descuento);
    }

    /**
     * Genera un reporte detallado del cálculo de prima.
     * Útil para transparencia con el cliente.
     */
    public String generarReporteCalculo(Cliente cliente, TipoPoliza tipoPoliza) {
        double primaBase = obtenerPrimaBase(tipoPoliza);
        double factorEdad = calcularFactorEdad(cliente.getEdad());
        double factorOcupacion = calcularFactorOcupacion(cliente.getOcupacion());
        double factorHistorial = calcularFactorHistorial(cliente.getCantidadSiniestros());
        double factorDependientes = calcularFactorDependientes(cliente.getDependientes());
        double primaFinal = calcularPrima(cliente, tipoPoliza);

        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE DE CÁLCULO DE PRIMA ===\n");
        reporte.append(String.format("Cliente: %s\n", cliente.getNombreCompleto()));
        reporte.append(String.format("Tipo de Póliza: %s\n\n", tipoPoliza.getDescripcion()));
        reporte.append(String.format("Prima Base: $%.2f\n", primaBase));
        reporte.append(String.format("Factor Edad (%d años): %.2f\n", cliente.getEdad(), factorEdad));
        reporte.append(String.format("Factor Ocupación: %.2f\n", factorOcupacion));
        reporte.append(String.format("Factor Historial (%d siniestros): %.2f\n",
                cliente.getCantidadSiniestros(), factorHistorial));
        reporte.append(String.format("Factor Dependientes: %.2f\n", factorDependientes));
        reporte.append(String.format("\nPrima Final Mensual: $%.2f\n", primaFinal));
        reporte.append(String.format("Prima Anual: $%.2f\n", primaFinal * 12));
        reporte.append("===================================");

        return reporte.toString();
    }
}
