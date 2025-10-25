package modelo;

/**
 * Enumeración de los posibles estados de una póliza.
 *
 * @author Conecta Seguros
 * @version 1.0
 */
public enum EstadoPoliza {
    /**
     * Póliza activa y en vigencia
     */
    ACTIVA,

    /**
     * Póliza suspendida temporalmente
     */
    SUSPENDIDA,

    /**
     * Póliza cancelada
     */
    CANCELADA,

    /**
     * Póliza vencida
     */
    VENCIDA
}

