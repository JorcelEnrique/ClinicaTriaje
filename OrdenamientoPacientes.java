package clinicatriaje;

import java.util.ArrayList;
import java.util.List;
import modelo.Paciente;

/**
 * Contiene algoritmos clásicos de ordenamiento manual para listas de pacientes.
 * Todos los métodos devuelven una nueva lista sin modificar la lista original.
 */
public class OrdenamientoPacientes {

    /**
     * Ordena los pacientes por DNI en orden ascendente (alfabético/numérico)
     * utilizando el algoritmo Insertion Sort.
     *
     * @param lista Lista original de pacientes.
     * @return Nueva lista ordenada por DNI ascendente.
     */
    public static List<Paciente> ordenarPorDni(List<Paciente> lista) {
        List<Paciente> copia = copiarLista(lista);

        for (int i = 1; i < copia.size(); i++) {
            Paciente actual = copia.get(i);
            int j = i - 1;

            while (j >= 0 && compararDni(copia.get(j), actual) > 0) {
                copia.set(j + 1, copia.get(j));
                j--;
            }
            copia.set(j + 1, actual);
        }

        return copia;
    }

    /**
     * Ordena los pacientes por prioridad de triaje ascendente (ROJO primero)
     * utilizando el algoritmo Bubble Sort. En caso de empate de prioridad,
     * desempata por orden de llegada ascendente.
     *
     * @param lista Lista original de pacientes.
     * @return Nueva lista ordenada por prioridad y orden de llegada.
     */
    public static List<Paciente> ordenarPorPrioridad(List<Paciente> lista) {
        List<Paciente> copia = copiarLista(lista);
        int n = copia.size();

        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (compararPrioridadYLlegada(copia.get(j), copia.get(j + 1)) > 0) {
                    Paciente temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) {
                break;
            }
        }

        return copia;
    }

    /**
     * Ordena los pacientes de mayor a menor edad utilizando el algoritmo Selection Sort.
     *
     * @param lista Lista original de pacientes.
     * @return Nueva lista ordenada por edad descendente.
     */
    public static List<Paciente> ordenarPorEdadDesc(List<Paciente> lista) {
        List<Paciente> copia = copiarLista(lista);
        int n = copia.size();

        for (int i = 0; i < n - 1; i++) {
            int indiceMayor = i;

            for (int j = i + 1; j < n; j++) {
                if (copia.get(j).getEdad() > copia.get(indiceMayor).getEdad()) {
                    indiceMayor = j;
                }
            }

            if (indiceMayor != i) {
                Paciente temp = copia.get(i);
                copia.set(i, copia.get(indiceMayor));
                copia.set(indiceMayor, temp);
            }
        }

        return copia;
    }

    private static List<Paciente> copiarLista(List<Paciente> lista) {
        List<Paciente> copia = new ArrayList<>();
        if (lista == null || lista.isEmpty()) {
            return copia;
        }
        for (Paciente p : lista) {
            if (p != null) {
                copia.add(p);
            }
        }
        return copia;
    }

    private static int compararDni(Paciente p1, Paciente p2) {
        String dni1 = (p1.getDni() == null) ? "" : p1.getDni();
        String dni2 = (p2.getDni() == null) ? "" : p2.getDni();
        return dni1.compareTo(dni2);
    }

    private static int compararPrioridadYLlegada(Paciente p1, Paciente p2) {
        int prio1 = (p1.getNivelTriaje() == null) ? Integer.MAX_VALUE : p1.getNivelTriaje().getPrioridad();
        int prio2 = (p2.getNivelTriaje() == null) ? Integer.MAX_VALUE : p2.getNivelTriaje().getPrioridad();

        if (prio1 != prio2) {
            return Integer.compare(prio1, prio2);
        }
        return Integer.compare(p1.getOrdenLlegada(), p2.getOrdenLlegada());
    }
}