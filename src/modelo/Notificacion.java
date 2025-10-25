package modelo;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Representa una notificación planificada para un cliente.
 */
public class Notificacion {
    private final String clienteId;
    private final String mensaje;
    private final LocalDate fechaEnvio;
    private final CanalNotificacion canal;
    private final Prioridad prioridad;

    public Notificacion(String clienteId, String mensaje, LocalDate fechaEnvio,
                        CanalNotificacion canal, Prioridad prioridad) {
        this.clienteId = Objects.requireNonNull(clienteId);
        this.mensaje = Objects.requireNonNull(mensaje);
        this.fechaEnvio = Objects.requireNonNull(fechaEnvio);
        this.canal = Objects.requireNonNull(canal);
        this.prioridad = Objects.requireNonNull(prioridad);
    }

    public String getClienteId() { return clienteId; }
    public String getMensaje() { return mensaje; }
    public LocalDate getFechaEnvio() { return fechaEnvio; }
    public CanalNotificacion getCanal() { return canal; }
    public Prioridad getPrioridad() { return prioridad; }
}

