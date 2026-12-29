package algoritmos;

import estructuras.ColaTriaje;
import java.util.List;
import modelo.Paciente;

/**
 * Coordina operaciones de triaje y busqueda sobre la cola.
 */
public class GestorTriaje {
    private final ColaTriaje cola;

    public GestorTriaje(ColaTriaje cola) {
        if (cola == null) {
            throw new IllegalArgumentException("La cola no puede ser nula.");
        }
        this.cola = cola;
    }

    public void ingresarPaciente(String dni, String nombre, int prioridad) {
        cola.registrar(new Paciente(dni, nombre, prioridad));
    }

    public Paciente siguienteEnAtencion() {
        return cola.verSiguiente();
    }

    public Paciente atender() {
        return cola.atenderSiguiente();
    }

    public Paciente buscarPorDni(String dni) {
        if (dni == null || dni.isBlank()) {
            return null;
        }
        String buscado = dni.trim();
        for (Paciente p : cola.listarPendientes()) {
            if (p.getDni().equalsIgnoreCase(buscado)) {
                return p;
            }
        }
        return null;
    }

    public List<Paciente> pendientesOrdenados() {
        return cola.listarPendientes();
    }
}