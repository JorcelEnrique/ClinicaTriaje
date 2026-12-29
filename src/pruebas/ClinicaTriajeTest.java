package pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import algoritmos.GestorTriaje;
import estructuras.ColaTriaje;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modelo.Paciente;
import org.junit.jupiter.api.Test;
import persistencia.ArchivoPacientes;

class ClinicaTriajeTest {

    @Test
    void atiendePrimeroMayorPrioridad() {
        ColaTriaje cola = new ColaTriaje();
        GestorTriaje gestor = new GestorTriaje(cola);

        gestor.ingresarPaciente("11111111", "Baja", 3);
        gestor.ingresarPaciente("22222222", "Alta", 1);
        gestor.ingresarPaciente("33333333", "Media", 2);

        Paciente primero = gestor.atender();
        assertNotNull(primero);
        assertEquals("22222222", primero.getDni());
        assertEquals(1, primero.getPrioridad());
    }

    @Test
    void guardaYCargaPacientesEnCsv() throws Exception {
        ArchivoPacientes archivo = new ArchivoPacientes();
        Path temporal = Files.createTempFile("pacientes_test", ".csv");

        try {
            List<Paciente> lista = List.of(
                    new Paciente("44444444", "Maria", 1),
                    new Paciente("55555555", "Jose", 2)
            );
            archivo.guardar(temporal, lista);

            List<Paciente> leidos = archivo.cargar(temporal);
            assertEquals(2, leidos.size());
            assertEquals("Maria", leidos.get(0).getNombre());
            assertNull(new GestorTriaje(new ColaTriaje()).buscarPorDni("99999999"));
        } finally {
            Files.deleteIfExists(temporal);
        }
    }
}