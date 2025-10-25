import modelo.*;
import servicio.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

/**
 * TestRunner minimalista estilo BDD/TDD con aserciones simples.
 * Ejecuta pruebas de las 4 funcionalidades y muestra PASS/FAIL.
 */
public class TestRunner {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Ejecutando pruebas ===");
        try { testCalculadoraPrimaPerfilBajoRiesgo(); pass("CP-001"); } catch (AssertionError e) { fail("CP-001", e); }
        try { testDescuentoHistorialLimpio(); pass("CP-003"); } catch (AssertionError e) { fail("CP-003", e); }
        try { testRecomendacionesBasicas(); pass("CP-006/8"); } catch (AssertionError e) { fail("CP-006/8", e); }
        try { testNotificacionVencimiento30Dias(); pass("CP-011"); } catch (AssertionError e) { fail("CP-011", e); }
        try { testAnaliticaResumen(); pass("CP-016/18"); } catch (AssertionError e) { fail("CP-016/18", e); }

        System.out.printf("\nRESULTADO: %d PASS, %d FAIL\n", passed, failed);
        if (failed > 0) System.exit(1);
    }

    // CP-001: Calcular prima básica para perfil de bajo riesgo
    private static void testCalculadoraPrimaPerfilBajoRiesgo() {
        Cliente c = new Cliente("1","Luis","Gomez", LocalDate.now().minusYears(40), "Docente", 0, 300);
        CalculadoraPrimas calc = new CalculadoraPrimas();
        double primaVida = calc.calcularPrima(c, TipoPoliza.VIDA);
        assert primaVida > 0 : "Prima debe ser positiva";
        assert Math.abs(primaVida - Math.round(primaVida*100)/100.0) < 1e-9 : "2 decimales";
    }

    // CP-003: Descuento por historial limpio
    private static void testDescuentoHistorialLimpio() {
        Cliente c = new Cliente("1","Ana","Lopez", LocalDate.now().minusYears(32), "Oficinista", 1, 400);
        CalculadoraPrimas calc = new CalculadoraPrimas();
        double p1 = calc.calcularPrima(c, TipoPoliza.SALUD);
        // agregar un siniestro para perder el descuento
        c.agregarSiniestro(new Siniestro("S1","P1", LocalDate.now().minusDays(10), LocalDate.now().minusDays(9), TipoSiniestro.ENFERMEDAD, "", 1000));
        double p2 = calc.calcularPrima(c, TipoPoliza.SALUD);
        assert p1 < p2 : "Con historial limpio debería ser menor";
    }

    // CP-006 y CP-008: Recomendaciones por perfil y presupuesto
    private static void testRecomendacionesBasicas() {
        Cliente c = new Cliente("1","Marta","Rios", LocalDate.now().minusYears(28), "Ingeniera", 2, 250);
        List<Poliza> catalogo = List.of(
                new Poliza("P1","Vida Básica", TipoPoliza.VIDA, 0, 100000, LocalDate.now(), LocalDate.now().plusYears(1), ""),
                new Poliza("P2","Auto Esencial", TipoPoliza.AUTO, 0, 20000, LocalDate.now(), LocalDate.now().plusYears(1), ""),
                new Poliza("P3","Salud Plus", TipoPoliza.SALUD, 0, 50000, LocalDate.now(), LocalDate.now().plusYears(1), "")
        );
        RecomendadorPolizas r = new RecomendadorPolizas();
        List<RecomendadorPolizas.Recomendacion> recs = r.recomendar(c, catalogo, 5);
        assert !recs.isEmpty() : "Debe recomendar al menos una";
        assert recs.size() <= 5 : "Máximo 5";
    }

    // CP-011: Notificación de vencimiento 30 días antes
    private static void testNotificacionVencimiento30Dias() {
        Poliza p = new Poliza("P1","Hogar", TipoPoliza.HOGAR, 0, 50000,
                LocalDate.now().minusMonths(10), LocalDate.now().plusDays(30), "");
        ServicioNotificaciones svc = new ServicioNotificaciones();
        List<Notificacion> ns = svc.generarNotificacionesVencimiento(List.of(p));
        assert ns.size() == 1 : "Debe generar una notificación";
        assert ns.get(0).getPrioridad() == Prioridad.ALTA : "Debe ser alta";
    }

    // CP-016 y CP-018: Resumen de siniestralidad
    private static void testAnaliticaResumen() {
        List<Siniestro> ss = new ArrayList<>();
        ss.add(new Siniestro("S1","P1", LocalDate.of(2025, Month.JANUARY, 10), LocalDate.of(2025, Month.JANUARY, 11), TipoSiniestro.ROBO, "", 1200));
        ss.add(new Siniestro("S2","P1", LocalDate.of(2025, Month.JANUARY, 20), LocalDate.of(2025, Month.JANUARY, 21), TipoSiniestro.ROBO, "", 800));
        ss.add(new Siniestro("S3","P1", LocalDate.of(2025, Month.FEBRUARY, 5), LocalDate.of(2025, Month.FEBRUARY, 6), TipoSiniestro.ACCIDENTE, "", 2000));

        AnaliticaSiniestros a = new AnaliticaSiniestros();
        AnaliticaSiniestros.Resumen r = a.calcularResumen(ss);
        assert r.conteoPorTipo.get(TipoSiniestro.ROBO) == 2 : "2 robos";
        assert r.conteoPorTipo.get(TipoSiniestro.ACCIDENTE) == 1 : "1 accidente";
        assert r.conteoPorMes.get(Month.JANUARY) == 2 : "2 en enero";
        assert Math.abs(r.montoPromedio - 1333.33) < 0.02 : "promedio aproximado";
    }

    private static void pass(String name) { System.out.println("[PASS] " + name); passed++; }
    private static void fail(String name, AssertionError e) { System.out.println("[FAIL] " + name + ": " + e.getMessage()); failed++; }
}

