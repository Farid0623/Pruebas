package modelo;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa un cliente del sistema de seguros.
 * Contiene información personal y su historial de pólizas y siniestros.
 *
 * @author Conecta Seguros
 * @version 1.0
 */
public class Cliente {
    private String id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private String ocupacion;
    private List<Poliza> polizas;
    private List<Siniestro> historialSiniestros;
    private int dependientes;
    private double presupuestoMensual;

    /**
     * Constructor completo para crear un cliente.
     *
     * @param id Identificador único del cliente
     * @param nombre Nombre del cliente
     * @param apellido Apellido del cliente
     * @param fechaNacimiento Fecha de nacimiento para calcular edad
     * @param ocupacion Ocupación profesional del cliente
     * @param dependientes Número de dependientes económicos
     * @param presupuestoMensual Presupuesto mensual disponible para seguros
     */
    public Cliente(String id, String nombre, String apellido, LocalDate fechaNacimiento,
                   String ocupacion, int dependientes, double presupuestoMensual) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.ocupacion = ocupacion;
        this.dependientes = dependientes;
        this.presupuestoMensual = presupuestoMensual;
        this.polizas = new ArrayList<>();
        this.historialSiniestros = new ArrayList<>();
    }

    /**
     * Calcula la edad actual del cliente.
     *
     * @return Edad en años
     */
    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    /**
     * Obtiene el nombre completo del cliente.
     *
     * @return Nombre y apellido concatenados
     */
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    /**
     * Agrega una póliza al historial del cliente.
     *
     * @param poliza Póliza a agregar
     */
    public void agregarPoliza(Poliza poliza) {
        this.polizas.add(poliza);
    }

    /**
     * Agrega un siniestro al historial del cliente.
     *
     * @param siniestro Siniestro a registrar
     */
    public void agregarSiniestro(Siniestro siniestro) {
        this.historialSiniestros.add(siniestro);
    }

    /**
     * Determina si el cliente tiene un historial limpio (sin siniestros).
     *
     * @return true si no tiene siniestros, false en caso contrario
     */
    public boolean tieneHistorialLimpio() {
        return historialSiniestros.isEmpty();
    }

    /**
     * Calcula el número total de siniestros del cliente.
     *
     * @return Cantidad de siniestros
     */
    public int getCantidadSiniestros() {
        return historialSiniestros.size();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public List<Poliza> getPolizas() {
        return new ArrayList<>(polizas);
    }

    public List<Siniestro> getHistorialSiniestros() {
        return new ArrayList<>(historialSiniestros);
    }

    public int getDependientes() {
        return dependientes;
    }

    public double getPresupuestoMensual() {
        return presupuestoMensual;
    }

    public void setPresupuestoMensual(double presupuestoMensual) {
        this.presupuestoMensual = presupuestoMensual;
    }
}

