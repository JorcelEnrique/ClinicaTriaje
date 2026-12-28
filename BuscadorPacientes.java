package clinicatriaje;

		import java.util.ArrayList;
		import java.util.List;
		import modelo.NivelTriaje;
		import modelo.Paciente;

		/**
		 * Proporciona algoritmos clásicos de búsqueda (binaria y lineal) para pacientes.
		 */
		public class BuscadorPacientes {

		    /**
		     * Busca un paciente por su DNI aplicando Búsqueda Binaria manual.
		     * Previamente ordena una copia de la lista usando
		     * {@link OrdenamientoPacientes#ordenarPorDni(List)}.
		     *
		     * @param lista Lista de pacientes donde buscar.
		     * @param dni   DNI exacto del paciente buscado.
		     * @return El {@link Paciente} encontrado, o null si no existe o los datos son inválidos.
		     */
		    public static Paciente buscarPorDniBinaria(List<Paciente> lista, String dni) {
		        if (lista == null || lista.isEmpty() || dni == null) {
		            return null;
		        }

		        List<Paciente> ordenada = OrdenamientoPacientes.ordenarPorDni(lista);
		        int izquierda = 0;
		        int derecha = ordenada.size() - 1;

		        while (izquierda <= derecha) {
		            int medio = izquierda + (derecha - izquierda) / 2;
		            Paciente actual = ordenada.get(medio);
		            String dniActual = (actual.getDni() == null) ? "" : actual.getDni();

		            int comparacion = dniActual.compareTo(dni);

		            if (comparacion == 0) {
		                return actual;
		            } else if (comparacion < 0) {
		                izquierda = medio + 1;
		            } else {
		                derecha = medio - 1;
		            }
		        }

		        return null;
		    }

		    /**
		     * Busca todos los pacientes que pertenezcan a un nivel de triaje específico
		     * utilizando Búsqueda Lineal.
		     *
		     * @param lista Lista de pacientes donde buscar.
		     * @param nivel Nivel de triaje a filtrar.
		     * @return Nueva lista con los pacientes que coinciden con el nivel indicado.
		     */
		    public static List<Paciente> buscarPorNivel(List<Paciente> lista, NivelTriaje nivel) {
		        List<Paciente> resultado = new ArrayList<>();
		        if (lista == null || lista.isEmpty() || nivel == null) {
		            return resultado;
		        }

		        for (Paciente p : lista) {
		            if (p != null && p.getNivelTriaje() == nivel) {
		                resultado.add(p);
		            }
		        }

		        return resultado;
		    }
		
	}


