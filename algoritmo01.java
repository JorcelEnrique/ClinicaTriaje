package modelo;

public enum NivelTriaje {
    ROJO(1, "Resucitacion - Atencion inmediata"),
    NARANJA(2, "Emergencia - Muy urgente"),
    AMARILLO(3, "Urgente"),
    VERDE(4, "Menos urgente"),
    AZUL(5, "No urgente - Consulta general");

    private final int prioridad;
    private final String descripcion;

    NivelTriaje(int prioridad, String descripcion) {
        this.prioridad = prioridad;
        this.descripcion = descripcion;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static NivelTriaje desdePrioridad(int prioridad) {
        for (NivelTriaje nivel : NivelTriaje.values()) {
            if (nivel.getPrioridad() == prioridad) {
                return nivel;
            }
        }
        return AZUL;
    }
}
