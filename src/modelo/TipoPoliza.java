package modelo;

/**
 * Enumeración de los tipos de póliza disponibles en el sistema.
 *
 * @author Conecta Seguros
 * @version 1.0
 */
public enum TipoPoliza {
    /**
     * Seguro de vida individual o familiar
     */
    VIDA("Seguro de Vida"),

    /**
     * Seguro para vehículos automotores
     */
    AUTO("Seguro de Automóvil"),

    /**
     * Seguro para vivienda y contenido
     */
    HOGAR("Seguro de Hogar"),

    /**
     * Seguro médico y hospitalario
     */
    SALUD("Seguro de Salud"),

    /**
     * Seguro para viajes nacionales e internacionales
     */
    VIAJE("Seguro de Viaje");

    private final String descripcion;

    TipoPoliza(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}

