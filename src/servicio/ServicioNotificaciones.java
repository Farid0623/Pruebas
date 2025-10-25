package servicio;

import modelo.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * FUNCIONALIDAD 3: Sistema de Notificaciones Automáticas
 *
 * Genera notificaciones para eventos como vencimiento de pólizas
 * y pagos pendientes. Ordena por prioridad y fecha.
 */
public class ServicioNotificaciones {

    /**
     * Genera notificaciones de vencimiento 30 días antes.
     * Permite escoger el canal (EMAIL, SMS, APP) para cubrir distintos medios.
     */
    public List<Notificacion> generarNotificacionesVencimiento(List<Poliza> polizas, CanalNotificacion canal) {
        List<Notificacion> notificaciones = new ArrayList<>();
        LocalDate hoy = LocalDate.now();
        for (Poliza poliza : polizas) {
            long dias = ChronoUnit.DAYS.between(hoy, poliza.getFechaVencimiento());
            if (dias == 30 && poliza.getEstado() == EstadoPoliza.ACTIVA) {
                notificaciones.add(new Notificacion(
                        "DESCONOCIDO",
                        "Tu póliza '" + poliza.getNombre() + "' vence en 30 días",
                        hoy,
                        canal,
                        Prioridad.ALTA
                ));
            }
        }
        notificaciones.sort(Comparator.comparing(Notificacion::getPrioridad).thenComparing(Notificacion::getFechaEnvio));
        return notificaciones;
    }

    /**
     * Backward compatibility: método antiguo que asume EMAIL como canal por defecto.
     */
    public List<Notificacion> generarNotificacionesVencimiento(List<Poliza> polizas) {
        return generarNotificacionesVencimiento(polizas, CanalNotificacion.EMAIL);
    }

    /**
     * Crea recordatorios recurrentes mensuales de pago.
     * Valida entrada: meses > 0 y desde != null.
     */
    public List<Notificacion> generarRecordatoriosPago(String clienteId, int meses, LocalDate desde, CanalNotificacion canal) {
        if (meses <= 0) {
            throw new IllegalArgumentException("meses debe ser positivo");
        }
        if (desde == null) {
            throw new IllegalArgumentException("desde no puede ser null");
        }
        List<Notificacion> notificaciones = new ArrayList<>();
        for (int i = 0; i < meses; i++) {
            LocalDate base = desde.plusMonths(i);
            LocalDate fecha = base.withDayOfMonth(Math.min(10, base.lengthOfMonth()));
            notificaciones.add(new Notificacion(
                    clienteId,
                    "Recordatorio de pago mensual",
                    fecha,
                    canal,
                    Prioridad.MEDIA
            ));
        }
        return notificaciones;
    }
}
