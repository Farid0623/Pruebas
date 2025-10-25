import modelo.*;
import servicio.*;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Demo rápida: calcular prima y mostrar reporte
        Cliente cliente = new Cliente(
                "C1", "Ana", "Pérez", LocalDate.now().minusYears(30),
                "Ingeniera de software", 1, 300.0
        );
        Poliza polizaVida = new Poliza(
                "P1", "Vida Básica", TipoPoliza.VIDA, 0,
                100000, LocalDate.now().minusMonths(1), LocalDate.now().plusMonths(11),
                "Cobertura de vida básica"
        );
        cliente.agregarPoliza(polizaVida);

        CalculadoraPrimas calc = new CalculadoraPrimas();
        double prima = calc.calcularPrima(cliente, TipoPoliza.VIDA);
        System.out.println("Prima calculada: $" + prima);
        System.out.println(calc.generarReporteCalculo(cliente, TipoPoliza.VIDA));

        // Recomendaciones rápidas según presupuesto
        RecomendadorPolizas recom = new RecomendadorPolizas();
        List<Poliza> catalogo = List.of(
                polizaVida,
                new Poliza("P2", "Auto Esencial", TipoPoliza.AUTO, 0, 20000, LocalDate.now(), LocalDate.now().plusYears(1), "Cobertura básica de auto"),
                new Poliza("P3", "Salud Plus", TipoPoliza.SALUD, 0, 50000, LocalDate.now(), LocalDate.now().plusYears(1), "Cobertura médica")
        );
        List<RecomendadorPolizas.Recomendacion> recomendaciones = recom.recomendar(cliente, catalogo, 5);
        System.out.println("Recomendaciones:");
        recomendaciones.forEach(r -> System.out.println("- " + r.poliza().getNombre() + " [score=" + String.format("%.2f", r.score()) + "]"));
    }
}
