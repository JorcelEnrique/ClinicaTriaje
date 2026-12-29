package app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import algoritmos.BuscadorPacientes;
import algoritmos.ClasificadorTriaje;
import algoritmos.EstadisticasClinica;
import algoritmos.OrdenamientoPacientes;
import estructuras.ColaPrioridadTriaje;
import estructuras.PilaHistorial;
import modelo.NivelTriaje;
import modelo.Paciente;
import persistencia.GestorArchivos;

/**
 * Menú de consola del Sistema de Triaje y Cola de Clínica.
 */
public class Main {

    private static final String RUTA_COLA = "datos/cola_espera.txt";
    private static final String RUTA_HISTORIAL = "datos/historial_atendidos.txt";

    private static final Scanner teclado = new Scanner(System.in);
    private static final ColaPrioridadTriaje cola = new ColaPrioridadTriaje();
    private static final PilaHistorial historial = new PilaHistorial();
    private static int siguienteOrden = 1;

    /**
     * Punto de entrada: carga los datos y muestra el menú.
     *
     * @param args argumentos de consola (no se usan)
     */
    public static void main(String[] args) {
        try {
            cargarDatos();
        } catch (IOException | RuntimeException e) {
            // Si la carga falla, se sale sin guardar para no borrar los datos
            System.out.println("No se pudieron cargar los datos: " + e.getMessage());
            System.out.println("Revise los archivos de la carpeta 'datos'.");
            return;
        }

        try {
            ejecutarMenu();
        } catch (NoSuchElementException e) {
            System.out.println("\nSe cerró la entrada de la consola.");
            guardarDatos();
        }
    }

    /**
     * Repite el menú hasta que el usuario elige salir.
     */
    private static void ejecutarMenu() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n===== CLÍNICA - TRIAJE =====");
            System.out.println("1. Registrar nuevo paciente");
            System.out.println("2. Ver cola de espera actual");
            System.out.println("3. Atender al siguiente paciente");
            System.out.println("4. Deshacer última atención");
            System.out.println("5. Buscar paciente por DNI");
            System.out.println("6. Ver historial de atendidos");
            System.out.println("7. Ver estadísticas de la clínica");
            System.out.println("8. Guardar datos manualmente");
            System.out.println("0. Guardar y salir");

            switch (leerEntero("Opción: ", 0, 8)) {
                case 1 -> registrarPaciente();
                case 2 -> verCola();
                case 3 -> atenderSiguiente();
                case 4 -> deshacerAtencion();
                case 5 -> buscarPorDni();
                case 6 -> verHistorial();
                case 7 -> System.out.println(EstadisticasClinica.generarResumen(
                        cola.obtenerListaPacientes(), obtenerAtendidos()));
                case 8 -> {
                    if (guardarDatos()) {
                        System.out.println("Datos guardados.");
                    }
                }
                case 0 -> {
                    // Si no se puede guardar, el programa sigue abierto
                    salir = guardarDatos();
                    if (salir) {
                        System.out.println("Datos guardados. ¡Hasta luego!");
                    }
                }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Reconstruye la cola y el historial desde los archivos y
     * calcula el siguiente número de llegada.
     *
     * @throws IOException si un archivo existe pero no se puede leer
     */
    private static void cargarDatos() throws IOException {
        List<Paciente> enEspera = GestorArchivos.cargarPacientes(RUTA_COLA);
        List<Paciente> atendidos = GestorArchivos.cargarPacientes(RUTA_HISTORIAL);

        enEspera.sort(Comparator.comparingInt(Paciente::getOrdenLlegada));
        for (Paciente p : enEspera) {
            cola.encolar(p);
            siguienteOrden = Math.max(siguienteOrden, p.getOrdenLlegada() + 1);
        }
        // El archivo va del más antiguo al más reciente
        for (Paciente p : atendidos) {
            historial.apilar(p);
            siguienteOrden = Math.max(siguienteOrden, p.getOrdenLlegada() + 1);
        }
    }

    /**
     * Guarda la cola y el historial en sus archivos.
     *
     * @return true si ambos se guardaron correctamente
     */
    private static boolean guardarDatos() {
        try {
            GestorArchivos.guardarPacientes(cola.obtenerListaPacientes(), RUTA_COLA);
            List<Paciente> atendidos = obtenerAtendidos();
            // Se invierte para guardar primero el más antiguo
            List<Paciente> antiguosPrimero = new ArrayList<>();
            for (int i = atendidos.size() - 1; i >= 0; i--) {
                antiguosPrimero.add(atendidos.get(i));
            }
            GestorArchivos.guardarPacientes(antiguosPrimero, RUTA_HISTORIAL);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene los atendidos vaciando la pila y volviéndola a llenar,
     * así el orden no depende de cómo se implementó la pila.
     *
     * @return lista de atendidos, del más reciente al más antiguo
     */
    private static List<Paciente> obtenerAtendidos() {
        List<Paciente> lista = new ArrayList<>();
        while (!historial.estaVacia()) {
            lista.add(historial.desapilar());
        }
        for (int i = lista.size() - 1; i >= 0; i--) {
            historial.apilar(lista.get(i));
        }
        return lista;
    }

    /**
     * Pide los datos de un paciente y lo agrega a la cola.
     */
    private static void registrarPaciente() {
        String dni = leerDni();
        if (buscar(cola.obtenerListaPacientes(), dni) != null) {
            System.out.println("Ese DNI ya está en la cola de espera.");
            return;
        }
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ", 0, 120);
        String sintoma = leerTexto("Síntoma: ");

        NivelTriaje nivel = ClasificadorTriaje.evaluarTriaje(sintoma, edad);
        System.out.println("Nivel sugerido: " + nivel.getPrioridad() + " - " + nivel
                + " (" + nivel.getDescripcion() + ")");
        for (NivelTriaje n : NivelTriaje.values()) {
            System.out.println("  " + n.getPrioridad() + ". " + n + " - " + n.getDescripcion());
        }
        int eleccion = leerEntero("0 para confirmar o 1-5 para cambiarlo: ", 0, 5);
        if (eleccion != 0) {
            nivel = NivelTriaje.desdePrioridad(eleccion);
        }

        cola.encolar(new Paciente(dni, nombre, edad, sintoma, nivel, siguienteOrden));
        siguienteOrden++;
        guardarDatos();
        System.out.println("Paciente registrado con nivel " + nivel + ".");
    }

    /**
     * Muestra la cola ordenada por prioridad y orden de llegada.
     */
    private static void verCola() {
        if (cola.estaVacia()) {
            System.out.println("No hay pacientes en espera.");
            return;
        }
        List<Paciente> copia = new ArrayList<>(cola.obtenerListaPacientes());
        copia.sort(Comparator
                .comparingInt((Paciente p) -> p.getNivelTriaje().getPrioridad())
                .thenComparingInt(Paciente::getOrdenLlegada));
        System.out.println("Pacientes en espera: " + cola.tamanio());
        mostrarLista(copia);
    }

    /**
     * Pasa al siguiente paciente de la cola al historial.
     */
    private static void atenderSiguiente() {
        if (cola.estaVacia()) {
            System.out.println("No hay pacientes en espera.");
            return;
        }
        Paciente p = cola.atenderSiguiente();
        historial.apilar(p);
        guardarDatos();
        System.out.println("Atendiendo a:");
        mostrarPaciente(p);
    }

    /**
     * Devuelve a la cola al último paciente atendido.
     */
    private static void deshacerAtencion() {
        if (historial.estaVacia()) {
            System.out.println("No hay atenciones para deshacer.");
            return;
        }
        if (buscar(cola.obtenerListaPacientes(), historial.verUltimo().getDni()) != null) {
            System.out.println("No se puede deshacer: ese DNI ya volvió a la cola.");
            return;
        }
        Paciente p = historial.desapilar();
        cola.encolar(p);
        guardarDatos();
        System.out.println("Volvió a la cola: " + p.getNombre());
    }

    /**
     * Busca un DNI en la cola de espera y en el historial.
     */
    private static void buscarPorDni() {
        String dni = leerDni();
        Paciente enCola = buscar(cola.obtenerListaPacientes(), dni);
        Paciente atendido = buscar(obtenerAtendidos(), dni);

        if (enCola != null) {
            System.out.println("En cola de espera:");
            mostrarPaciente(enCola);
        }
        if (atendido != null) {
            System.out.println("En el historial de atendidos:");
            mostrarPaciente(atendido);
        }
        if (enCola == null && atendido == null) {
            System.out.println("No se encontró el DNI " + dni + ".");
        }
    }

    /**
     * Ordena una copia por DNI y aplica la búsqueda binaria.
     *
     * @param pacientes lista donde buscar
     * @param dni       DNI buscado
     * @return el paciente encontrado o null si no está
     */
    private static Paciente buscar(List<Paciente> pacientes, String dni) {
        List<Paciente> copia = new ArrayList<>(pacientes);
        OrdenamientoPacientes.ordenarPorDni(copia);
        return BuscadorPacientes.buscarPorDniBinaria(copia, dni);
    }

    /**
     * Muestra el historial en el orden que elija el usuario.
     */
    private static void verHistorial() {
        if (historial.estaVacia()) {
            System.out.println("El historial está vacío.");
            return;
        }
        System.out.println("1. Más recientes primero");
        System.out.println("2. Ordenado por DNI");
        System.out.println("3. Ordenado por edad (descendente)");
        int opcion = leerEntero("Opción: ", 1, 3);

        List<Paciente> atendidos = obtenerAtendidos();
        if (opcion == 2) {
            OrdenamientoPacientes.ordenarPorDni(atendidos);
        } else if (opcion == 3) {
            OrdenamientoPacientes.ordenarPorEdadDesc(atendidos);
        }
        mostrarLista(atendidos);
    }

    /**
     * Imprime cada paciente de la lista.
     *
     * @param pacientes lista que se va a mostrar
     */
    private static void mostrarLista(List<Paciente> pacientes) {
        for (Paciente p : pacientes) {
            mostrarPaciente(p);
        }
    }

    /**
     * Imprime los datos de un paciente en una línea.
     *
     * @param p paciente que se va a mostrar
     */
    private static void mostrarPaciente(Paciente p) {
        System.out.println("Orden " + p.getOrdenLlegada()
                + " | Prioridad " + p.getNivelTriaje().getPrioridad()
                + " " + p.getNivelTriaje()
                + " | DNI " + p.getDni()
                + " | " + p.getNombre()
                + " | " + p.getEdad() + " años"
                + " | " + p.getSintoma());
    }

    /**
     * Pide un número entero hasta que sea válido y esté en el rango.
     *
     * @param mensaje texto que se muestra
     * @param minimo  menor valor aceptado
     * @param maximo  mayor valor aceptado
     * @return el número ingresado
     */
    private static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            try {
                int numero = Integer.parseInt(teclado.nextLine().trim());
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // Se muestra el mismo aviso que para un número fuera de rango
            }
            System.out.println("Ingrese un número entre " + minimo + " y " + maximo + ".");
        }
    }

    /**
     * Pide un texto no vacío y reemplaza los posibles separadores del archivo.
     *
     * @param mensaje texto que se muestra
     * @return el texto limpio
     */
    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().replaceAll("[;|]", " ").trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este dato no puede estar vacío.");
        }
    }

    /**
     * Pide un DNI de 8 dígitos.
     *
     * @return el DNI ingresado
     */
    private static String leerDni() {
        while (true) {
            System.out.print("DNI (8 dígitos): ");
            String dni = teclado.nextLine().trim();
            if (dni.matches("\\d{8}")) {
                return dni;
            }
            System.out.println("DNI no válido.");
        }
    }
}
