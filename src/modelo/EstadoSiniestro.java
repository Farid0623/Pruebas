package modelo;

/**
 * Enumeración de estados posibles de un siniestro.
 *
 * @author Conecta Seguros
 * @version 1.0
 */
public enum EstadoSiniestro {
    /**
     * Siniestro reportado y en proceso de revisión
     */
    EN_REVISION,

    /**
     * Siniestro aprobado para pago
     */
    APROBADO,

    /**
     * Siniestro rechazado
     */
    RECHAZADO,

    /**
     * Pago del siniestro completado
     */
    PAGADO
}

