package persistencia;

import java.util.ArrayList;
import java.util.List;
import modelo.Paciente;
import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.Objects;

/**
 * Persistencia orientada a objetos con Neodatis ODB (.odb).
 */
public class RepositorioNeodatis {
    private final String rutaArchivo;

    public RepositorioNeodatis(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public void guardar(Paciente paciente) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(rutaArchivo);
            odb.store(paciente);
        } finally {
            if (odb != null) {
                odb.close();
            }
        }
    }

    public List<Paciente> listarTodos() {
        ODB odb = null;
        List<Paciente> pacientes = new ArrayList<>();
        try {
            odb = ODBFactory.open(rutaArchivo);
            Objects<Paciente> objetos = odb.getObjects(Paciente.class);
            while (objetos.hasNext()) {
                pacientes.add(objetos.next());
            }
        } finally {
            if (odb != null) {
                odb.close();
            }
        }
        return pacientes;
    }
}