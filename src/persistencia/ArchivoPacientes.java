package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import modelo.Paciente;

/**
 * Guarda y carga pacientes en formato CSV simple (dni,nombre,prioridad).
 */
public class ArchivoPacientes {

    public void guardar(Path ruta, List<Paciente> pacientes) throws IOException {
        Path parent = ruta.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardCharsets.UTF_8)) {
            writer.write("dni,nombre,prioridad");
            writer.newLine();
            for (Paciente p : pacientes) {
                String nombreLimpio = p.getNombre().replace(",", " ");
                writer.write(p.getDni() + "," + nombreLimpio + "," + p.getPrioridad());
                writer.newLine();
            }
        }
    }

    public List<Paciente> cargar(Path ruta) throws IOException {
        List<Paciente> resultado = new ArrayList<>();
        if (!Files.exists(ruta)) {
            return resultado;
        }
        try (BufferedReader reader = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            String linea;
            boolean primera = true;
            while ((linea = reader.readLine()) != null) {
                String trim = linea.trim();
                if (trim.isEmpty()) continue;
                if (primera && trim.toLowerCase().startsWith("dni,")) {
                    primera = false;
                    continue;
                }
                primera = false;
                String[] partes = trim.split(",", 3);
                if (partes.length == 3) {
                    int prioridad = Integer.parseInt(partes[2].trim());
                    resultado.add(new Paciente(partes[0].trim(), partes[1].trim(), prioridad));
                }
            }
        }
        return resultado;
    }
}