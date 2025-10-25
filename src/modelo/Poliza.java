package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Representa una póliza de seguro en el sistema.
 * Contiene información sobre el tipo de cobertura, costos y vigencia.
 *
 * @author Conecta Seguros
 * @version 1.0
 */
public class Poliza {
    private String id;
    private String nombre;
    private TipoPoliza tipo;
    private double primaMensual;
    private double montoCobertura;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private EstadoPoliza estado;
    private String descripcion;

    /**
     * Constructor completo para crear una póliza.
     *
     * @param id Identificador único de la póliza
     * @param nombre Nombre de la póliza
     * @param tipo Tipo de póliza (vida, auto, hogar, etc.)
     * @param primaMensual Costo mensual de la póliza
     * @param montoCobertura Monto máximo de cobertura
     * @param fechaInicio Fecha de inicio de vigencia
     * @param fechaVencimiento Fecha de vencimiento
     * @param descripcion Descripción detallada de la cobertura
     */
    public Poliza(String id, String nombre, TipoPoliza tipo, double primaMensual,
                  double montoCobertura, LocalDate fechaInicio, LocalDate fechaVencimiento,
                  String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.primaMensual = primaMensual;
        this.montoCobertura = montoCobertura;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = EstadoPoliza.ACTIVA;
        this.descripcion = descripcion;
    }

    /**
     * Verifica si la póliza está vigente en la fecha actual.
     *
     * @return true si está vigente, false en caso contrario
     */
    public boolean estaVigente() {
        LocalDate hoy = LocalDate.now();
        return !hoy.isBefore(fechaInicio) && !hoy.isAfter(fechaVencimiento)
               && estado == EstadoPoliza.ACTIVA;
    }

    /**
     * Calcula los días restantes hasta el vencimiento.
     *
     * @return Número de días hasta el vencimiento (negativo si ya venció)
     */
    public long diasHastaVencimiento() {
        return ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimiento);
    }

    /**
     * Verifica si la póliza está próxima a vencer (menos de 30 días).
     *
     * @return true si vence en menos de 30 días, false en caso contrario
     */
    public boolean proximaAVencer() {
        long dias = diasHastaVencimiento();
        return dias >= 0 && dias <= 30;
    }

    /**
     * Calcula el costo anual de la póliza.
     *
     * @return Prima mensual multiplicada por 12
     */
    public double getCostoAnual() {
        return primaMensual * 12;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoPoliza getTipo() {
        return tipo;
    }

    public double getPrimaMensual() {
        return primaMensual;
    }

    public void setPrimaMensual(double primaMensual) {
        this.primaMensual = primaMensual;
    }

    public double getMontoCobertura() {
        return montoCobertura;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public EstadoPoliza getEstado() {
        return estado;
    }

    public void setEstado(EstadoPoliza estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - $%.2f/mes - Cobertura: $%.2f",
                           nombre, tipo, primaMensual, montoCobertura);
    }
}
