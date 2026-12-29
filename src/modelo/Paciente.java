package modelo;

import java.util.Objects;

/**
 * Representa un paciente en el sistema de triaje.
 */
public class Paciente implements Comparable<Paciente> {
    private final String dni;
    private final String nombre;
    private final int prioridad; // 1 = alta, 2 = media, 3 = baja

    public Paciente(String dni, String nombre, int prioridad) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI no puede estar vacio.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (prioridad < 1 || prioridad > 3) {
            throw new IllegalArgumentException("La prioridad debe ser 1, 2 o 3.");
        }
        this.dni = dni.trim();
        this.nombre = nombre.trim();
        this.prioridad = prioridad;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public int compareTo(Paciente otro) {
        int cmp = Integer.compare(this.prioridad, otro.prioridad);
        if (cmp != 0) {
            return cmp;
        }
        return this.dni.compareTo(otro.dni);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Paciente otro)) return false;
        return Objects.equals(dni, otro.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (prioridad %d)", dni, nombre, prioridad);
    }
}