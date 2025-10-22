package unpsjb.labprog.backend.model;

public enum Estado {
    PENDIENTE ("Pendiente"),
    PLANIFICADO ("Planificado"),
    NO_PLANIFICABLE ("No planificable"),
    FINALIZADO ("Finalizado");

    private final String descripcion;

    private Estado(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
