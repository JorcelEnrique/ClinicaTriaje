package estructuras;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import modelo.Paciente;

/**
 * Cola de prioridad para atender pacientes segun su nivel de triaje.
 */
public class ColaTriaje {
    private final PriorityQueue<Paciente> cola = new PriorityQueue<>();

    public void registrar(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo.");
        }
        cola.offer(paciente);
    }

    public Paciente atenderSiguiente() {
        return cola.poll();
    }

    public Paciente verSiguiente() {
        return cola.peek();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }

    public int tamano() {
        return cola.size();
    }

    public List<Paciente> listarPendientes() {
        List<Paciente> copia = new ArrayList<>(cola);
        Collections.sort(copia);
        return copia;
    }
}