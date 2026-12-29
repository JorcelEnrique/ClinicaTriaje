package app;

import algoritmos.GestorTriaje;
import estructuras.ColaTriaje;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import modelo.Paciente;
import persistencia.ArchivoPacientes;

/**
 * Punto de entrada de demostracion para ClinicaTriaje.
 */
public class Main {
    public static void main(String[] args) {
        ColaTriaje cola = new ColaTriaje();
        GestorTriaje gestor = new GestorTriaje(cola);

        gestor.ingresarPaciente("70112233", "Ana Perez", 3);
        gestor.ingresarPaciente("70445566", "Luis Gomez", 1);
        gestor.ingresarPaciente("70998877", "Carla Rojas", 2);

        System.out.println("Siguiente en atencion: " + gestor.siguienteEnAtencion());
        System.out.println("Pendientes ordenados: " + gestor.pendientesOrdenados());

        Paciente buscado = gestor.buscarPorDni("70998877");
        System.out.println("Busqueda DNI 70998877: " + buscado);

        ArchivoPacientes archivo = new ArchivoPacientes();
        Path csv = Path.of("datos", "pacientes.csv");
        try {
            archivo.guardar(csv, gestor.pendientesOrdenados());
            List<Paciente> cargados = archivo.cargar(csv);
            System.out.println("Cargados desde CSV (" + cargados.size() + "): " + cargados);
        } catch (IOException e) {
            System.err.println("Error de archivo: " + e.getMessage());
        }
    }
}