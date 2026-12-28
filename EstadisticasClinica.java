package clinicatriaje;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import modelo.NivelTriaje;
import modelo.Paciente;
		/**
		 * Calcula estadísticas y genera reportes resumidos sobre los pacientes
		 * en espera y atendidos de la clínica.
		 */
		public class EstadisticasClinica {

		    /**
		     * Cuenta cuántos pacientes hay por cada nivel de triaje.
		     * Inicializa los 5 niveles en 0.
		     *
		     * @param lista Lista de pacientes a contabilizar.
		     * @return Mapa con cada {@link NivelTriaje} y su cantidad de pacientes.
		     */
		    public static Map<NivelTriaje, Integer> contarPorNivel(List<Paciente> lista) {
		        Map<NivelTriaje, Integer> conteo = new LinkedHashMap<>();
		        for (NivelTriaje nivel : NivelTriaje.values()) {
		            conteo.put(nivel, 0);
		        }

		        if (lista == null || lista.isEmpty()) {
		            return conteo;
		        }

		        for (Paciente p : lista) {
		            if (p != null && p.getNivelTriaje() != null) {
		                NivelTriaje nivel = p.getNivelTriaje();
		                conteo.put(nivel, conteo.get(nivel) + 1);
		            }
		        }

		        return conteo;
		    }

		    /**
		     * Calcula la edad promedio de los pacientes en la lista.
		     *
		     * @param lista Lista de pacientes.
		     * @return Edad promedio, o 0.0 si la lista es nula o está vacía.
		     */
		    public static double calcularEdadPromedio(List<Paciente> lista) {
		        if (lista == null || lista.isEmpty()) {
		            return 0.0;
		        }

		        int sumaEdades = 0;
		        int cantidadValidos = 0;

		        for (Paciente p : lista) {
		            if (p != null) {
		                sumaEdades += p.getEdad();
		                cantidadValidos++;
		            }
		        }

		        if (cantidadValidos == 0) {
		            return 0.0;
		        }

		        return (double) sumaEdades / cantidadValidos;
		    }

		    /**
		     * Genera un reporte de texto formateado con el resumen general de la clínica:
		     * total en espera, total atendidos, promedio de edad y conteo por nivel de triaje.
		     *
		     * @param enEspera  Lista de pacientes en espera.
		     * @param atendidos Lista de pacientes ya atendidos.
		     * @return Cadena de texto con el reporte formateado.
		     */
		    public static String generarResumen(List<Paciente> enEspera, List<Paciente> atendidos) {
		        List<Paciente> todos = new ArrayList<>();
		        int totalEspera = 0;
		        int totalAtendidos = 0;

		        if (enEspera != null) {
		            for (Paciente p : enEspera) {
		                if (p != null) {
		                    todos.add(p);
		                    totalEspera++;
		                }
		            }
		        }

		        if (atendidos != null) {
		            for (Paciente p : atendidos) {
		                if (p != null) {
		                    todos.add(p);
		                    totalAtendidos++;
		                }
		            }
		        }

		        double edadPromedio = calcularEdadPromedio(todos);
		        Map<NivelTriaje, Integer> conteo = contarPorNivel(todos);

		        StringBuilder sb = new StringBuilder();
		        sb.append("=== RESUMEN DE LA CLÍNICA ===\n");
		        sb.append("Pacientes en espera : ").append(totalEspera).append("\n");
		        sb.append("Pacientes atendidos : ").append(totalAtendidos).append("\n");
		        sb.append("Total registrados   : ").append(todos.size()).append("\n");
		        sb.append(String.format("Edad promedio       : %.2f años\n", edadPromedio));
		        sb.append("--- Conteo por Nivel de Triaje ---\n");

		        for (NivelTriaje nivel : NivelTriaje.values()) {
		            sb.append(String.format("- %-8s : %d\n", nivel.name(), conteo.get(nivel)));
		        }

		        return sb.toString();
		    }
		

	}


