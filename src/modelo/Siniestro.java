package modelo;

import java.time.LocalDate;

/**
 * Representa un siniestro reportado en una póliza.
 * Contiene información sobre el incidente y su resolución.
 *
 * @author Conecta Seguros
 * @version 1.0
 */
public class Siniestro {
    private String id;
    private String polizaId;
    private LocalDate fechaOcurrencia;
    private LocalDate fechaReporte;
    private TipoSiniestro tipo;
    private String descripcion;
    private double montoReclamado;
    private double montoAprobado;
    private EstadoSiniestro estado;

    /**
     * Constructor completo para crear un siniestro.
     *
     * @param id Identificador único del siniestro
     * @param polizaId ID de la póliza asociada
     * @param fechaOcurrencia Fecha en que ocurrió el siniestro
     * @param fechaReporte Fecha en que se reportó
     * @param tipo Tipo de siniestro
     * @param descripcion Descripción detallada del incidente
     * @param montoReclamado Monto solicitado por el cliente
     */
    public Siniestro(String id, String polizaId, LocalDate fechaOcurrencia,
                     LocalDate fechaReporte, TipoSiniestro tipo, String descripcion,
                     double montoReclamado) {
        this.id = id;
        this.polizaId = polizaId;
        this.fechaOcurrencia = fechaOcurrencia;
        this.fechaReporte = fechaReporte;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.montoReclamado = montoReclamado;
        this.montoAprobado = 0.0;
        this.estado = EstadoSiniestro.EN_REVISION;
    }

    /**
     * Aprueba el siniestro con un monto específico.
     *
     * @param monto Monto aprobado para el pago
     */
    public void aprobar(double monto) {
        this.montoAprobado = monto;
        this.estado = EstadoSiniestro.APROBADO;
    }

    /**
     * Rechaza el siniestro.
     */
    public void rechazar() {
        this.montoAprobado = 0.0;
        this.estado = EstadoSiniestro.RECHAZADO;
    }

    /**
     * Verifica si el siniestro fue aprobado.
     *
     * @return true si está aprobado, false en caso contrario
     */
    public boolean fueAprobado() {
        return estado == EstadoSiniestro.APROBADO;
    }

    /**
     * Calcula el porcentaje de cobertura aprobado.
     *
     * @return Porcentaje aprobado respecto al monto reclamado
     */
    public double getPorcentajeCobertura() {
        if (montoReclamado == 0) return 0.0;
        return (montoAprobado / montoReclamado) * 100.0;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getPolizaId() {
        return polizaId;
    }

    public LocalDate getFechaOcurrencia() {
        return fechaOcurrencia;
    }

    public LocalDate getFechaReporte() {
        return fechaReporte;
    }

    public TipoSiniestro getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getMontoReclamado() {
        return montoReclamado;
    }

    public double getMontoAprobado() {
        return montoAprobado;
    }

    public EstadoSiniestro getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return String.format("Siniestro %s - %s - $%.2f reclamado", id, tipo, montoReclamado);
    }
}

