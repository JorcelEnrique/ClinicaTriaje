package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import modelo.Paciente;

/**
 * Lee y escribe listas de pacientes en archivos de texto UTF-8,
 * con un paciente por línea.
 */
public class GestorArchivos {

    /** Constructor privado: la clase solo tiene métodos estáticos. */
    private GestorArchivos() {
    }

    /**
     * Guarda los pacientes en el archivo, reemplazando su contenido anterior.
     * Si la carpeta padre no existe, la crea.
     *
     * @param pacientes   lista de pacientes que se va a guardar
     * @param rutaArchivo ruta del archivo de destino
     * @throws IOException si no se puede crear la carpeta o escribir el archivo
     */
    public static void guardarPacientes(List<Paciente> pacientes, String rutaArchivo)
            throws IOException {
        File archivo = new File(rutaArchivo);
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta: " + carpeta.getPath());
        }

        // try-with-resources cierra el archivo aunque ocurra un error
        try (BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            for (Paciente paciente : pacientes) {
                escritor.write(paciente.toLineaArchivo());
                escritor.newLine();
            }
        }
    }

    /**
     * Carga los pacientes de un archivo, ignorando las líneas vacías.
     *
     * @param rutaArchivo ruta del archivo de origen
     * @return los pacientes en el orden del archivo; lista vacía si no existe
     * @throws IOException si el archivo existe pero no se puede leer
     */
    public static List<Paciente> cargarPacientes(String rutaArchivo) throws IOException {
        List<Paciente> pacientes = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return pacientes;
        }

        try (BufferedReader lector = new BufferedReader(new InputStreamReader(
                new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    pacientes.add(Paciente.desdeLineaArchivo(linea));
                }
            }
        }
        return pacientes;
    }
}
