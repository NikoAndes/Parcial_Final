package gestorparque;

import java.io.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Clase que gestiona las operaciones del parque temático.
 * Maneja las atracciones, registros de visitas y comandos del sistema.
 */
public class GestorParque {

    // Mapa de atracciones (nombre -> objeto Atraccion)
    private Map<String, Atraccion> atracciones;

    // Lista ordenada de atracciones para mantener el orden de entrada
    private List<Atraccion> listaAtracciones;

    // Lista de registros de visitas
    private List<RegistroVisita> registrosVisitas;

    // Almacenar últimos eventos de simulación (sequence, atraccion, estado)
    private List<String[]> ultimoEventoSimulacion = new ArrayList<>();

    // Añadir listas de nombres y apellidos para generación aleatoria
    private static final String[] NOMBRES = {
        "Sofía","Valentina","Isabella","Camila","Catalina","María","Lucía","Martina",
        "Mateo","Santiago","Sebastián","Martín","Diego","Daniel","Lucas","Samuel"
    };
    private static final String[] APELLIDOS = {
        "García","Rodríguez","Martínez","López","Hernández","Pérez","Gómez","Díaz",
        "Rojas","Vargas","Castro","Morales","Santos","Ramírez","Ortega","Silva"
    };

    /**
     * Constructor del gestor del parque.
     */
    public GestorParque() {
        this.atracciones = new HashMap<>();
        this.listaAtracciones = new ArrayList<>();
        this.registrosVisitas = new ArrayList<>();
    }

    /**
     * Agrega una nueva atracción al parque.
     */
    public void agregarAtraccion(String nombre, int capacidad, int duracion) {
        Atraccion atraccion = new Atraccion(nombre, capacidad, duracion);
        atracciones.put(nombre, atraccion);
        listaAtracciones.add(atraccion);
    }

    /**
     * Agrega un registro de visita al sistema y asocia el tiempo a la atracción.
     */
    public void agregarRegistroVisita(String nombreVisitante, String nombreAtraccion, int tiempoEspera) {
        RegistroVisita registro = new RegistroVisita(nombreVisitante, nombreAtraccion, tiempoEspera);
        registrosVisitas.add(registro);

        Atraccion atraccion = atracciones.get(nombreAtraccion);
        if (atraccion != null) {
            atraccion.agregarTiempoEspera(tiempoEspera);
        }
    }

    /**
     * Lista todas las atracciones ordenadas por duración ascendente.
     */
    public String listarAtracciones() {
        List<Atraccion> atraccionesOrdenadas = new ArrayList<>(listaAtracciones);
        Collections.sort(atraccionesOrdenadas);

        StringBuilder resultado = new StringBuilder();
        for (Atraccion atraccion : atraccionesOrdenadas) {
            resultado.append(atraccion.toString()).append("\n");
        }
        return resultado.toString().trim();
    }

    /**
     * Consulta los datos de una atracción específica: devuelve el promedio de espera (entero) o mensaje si no existe.
     */
    public String consultarAtraccion(String nombreAtraccion) {
        Atraccion atraccion = atracciones.get(nombreAtraccion);
        if (atraccion == null) {
            return "Atracción no encontrada: " + nombreAtraccion;
        }
        int promedio = atraccion.calcularPromedioEspera();
        return String.valueOf(promedio);
    }

    /**
     * Simula la apertura y cierre secuencial de todas las atracciones.
     */
    public String simularAperturaCierre() {
        StringBuilder resultado = new StringBuilder();
        for (Atraccion atraccion : listaAtracciones) {
            String nombre = atraccion.getNombre();
            for (int i = 0; i < 3; i++) {
                resultado.append(nombre).append(" ABIERTA\n");
                resultado.append(nombre).append(" CERRADA\n");
            }
        }
        return resultado.toString().trim();
    }

    /**
     * Genera los eventos de simulación concurrente y los devuelve como lista de arrays: {sequence, atraccion, estado}
     */
    public List<String[]> generarEventosSimulacionConcurrencia() {
        List<String[]> eventos = Collections.synchronizedList(new ArrayList<>());
        AtomicInteger seq = new AtomicInteger(1);
        List<Thread> hilos = new ArrayList<>();

        for (Atraccion atraccion : listaAtracciones) {
            Thread hilo = new Thread(() -> {
                String nombre = atraccion.getNombre();
                for (int i = 0; i < 3; i++) {
                    eventos.add(new String[]{String.valueOf(seq.getAndIncrement()), nombre, "ABIERTA"});
                    try { Thread.sleep(10); } catch (InterruptedException ignored) {}
                    eventos.add(new String[]{String.valueOf(seq.getAndIncrement()), nombre, "CERRADA"});
                    try { Thread.sleep(10); } catch (InterruptedException ignored) {}
                }
            });
            hilos.add(hilo);
            hilo.start();
        }

        for (Thread h : hilos) {
            try { h.join(); } catch (InterruptedException ignored) {}
        }

        ultimoEventoSimulacion = new ArrayList<>(eventos);
        return eventos;
    }

    /**
     * Simula la apertura/cierre concurrente y concatena el timeline por visitante al final (texto).
     */
    public String simularConcurrente() {
        List<String[]> eventos = generarEventosSimulacionConcurrencia();
        StringBuilder resultado = new StringBuilder();

        for (String[] ev : eventos) {
            resultado.append(ev[1]).append(" ").append(ev[2]).append("\n");
        }

        String timeline = obtenerTimelineTexto();
        if (!timeline.isEmpty()) {
            resultado.append("\n\nTIMELINE POR VISITANTE\n");
            resultado.append("----------------------\n");
            resultado.append(timeline).append("\n");
        } else {
            resultado.append("\n\nNo hay registros de visitantes para mostrar en el timeline.\n");
        }

        return resultado.toString().trim();
    }

    /**
     * Exporta la última simulación (o genera una nueva si no existe) a un archivo CSV.
     */
    public void exportarSimulacionCSV(File archivo) throws IOException {
        if (ultimoEventoSimulacion == null || ultimoEventoSimulacion.isEmpty()) {
            generarEventosSimulacionConcurrencia();
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
            pw.println("sequence,atraccion,estado");
            for (String[] ev : ultimoEventoSimulacion) {
                pw.printf("%s,%s,%s%n", ev[0], ev[1].replace(",", " "), ev[2]);
            }

            pw.println();
            pw.println("visitante,atraccion,tiempo");
            for (RegistroVisita r : registrosVisitas) {
                pw.printf("%s,%s,%d%n", r.getNombreVisitante().replace(",", " "), r.getNombreAtraccion().replace(",", " "), r.getTiempoEspera());
            }

            pw.println();
            pw.println("visitante,tiempo_total");
            Map<String, Integer> totales = new LinkedHashMap<>();
            for (RegistroVisita r : registrosVisitas) {
                totales.put(r.getNombreVisitante(), totales.getOrDefault(r.getNombreVisitante(), 0) + r.getTiempoEspera());
            }
            for (Map.Entry<String, Integer> e : totales.entrySet()) {
                pw.printf("%s,%d%n", e.getKey().replace(",", " "), e.getValue());
            }
        }
    }

    /**
     * Importa las atracciones y registros desde un archivo CSV con el formato:
     * N
     * nombre,capacidad,duracion  (N líneas)
     * M
     * visitante,atraccion,tiempo  (M líneas)
     *
     * Reemplaza los datos actuales.
     */
    public void importarDesdeCSV(File archivo) throws IOException {
        try (Scanner sc = new Scanner(archivo, "UTF-8")) {
            atracciones.clear();
            listaAtracciones.clear();
            registrosVisitas.clear();

            // Leer número de atracciones
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                int n;
                try {
                    n = Integer.parseInt(line);
                } catch (NumberFormatException ex) {
                    throw new IOException("Formato inválido: número de atracciones no válido");
                }

                for (int i = 0; i < n; i++) {
                    if (!sc.hasNextLine()) throw new IOException("Archivo incompleto (atracciones)");
                    String l = sc.nextLine().trim();
                    if (l.isEmpty()) { i--; continue; }
                    String[] p = l.split(",");
                    if (p.length < 3) throw new IOException("Línea de atracción con formato incorrecto: " + l);
                    String nombre = p[0].trim();
                    int capacidad = Integer.parseInt(p[1].trim());
                    int duracion = Integer.parseInt(p[2].trim());
                    agregarAtraccion(nombre, capacidad, duracion);
                }

                // Leer número de registros
                if (!sc.hasNextLine()) return;
                String lineM = sc.nextLine().trim();
                while (lineM.isEmpty() && sc.hasNextLine()) lineM = sc.nextLine().trim();
                if (lineM.isEmpty()) return;
                int m;
                try {
                    m = Integer.parseInt(lineM);
                } catch (NumberFormatException ex) {
                    throw new IOException("Formato inválido: número de registros no válido");
                }

                for (int i = 0; i < m; i++) {
                    if (!sc.hasNextLine()) throw new IOException("Archivo incompleto (registros)");
                    String l = sc.nextLine().trim();
                    if (l.isEmpty()) { i--; continue; }
                    String[] p = l.split(",");
                    if (p.length < 3) throw new IOException("Línea de registro con formato incorrecto: " + l);
                    String visitante = p[0].trim();
                    String atr = p[1].trim();
                    int tiempo = Integer.parseInt(p[2].trim());
                    agregarRegistroVisita(visitante, atr, tiempo);
                }

                // terminado
                return;
            }
        }
    }

    /**
     * Simula/crea n visitantes aleatorios asignados a atracciones existentes.
     */
    public List<RegistroVisita> generarVisitantesAleatorios(int n, int minWait, int maxWait) {
        List<RegistroVisita> creados = new ArrayList<>();
        if (listaAtracciones.isEmpty() || n <= 0) {
            return creados;
        }

        Random rand = new Random();
        Set<String> usados = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String nombre = generarNombreAleatorio(rand);
            String base = nombre;
            int suf = 1;
            while (usados.contains(nombre) || existeVisitante(nombre)) {
                nombre = base + " " + suf;
                suf++;
            }
            usados.add(nombre);

            Atraccion atr = listaAtracciones.get(rand.nextInt(listaAtracciones.size()));
            int espera = minWait + rand.nextInt(Math.max(1, maxWait - minWait + 1));

            agregarRegistroVisita(nombre, atr.getNombre(), espera);
            RegistroVisita creado = new RegistroVisita(nombre, atr.getNombre(), espera);
            creados.add(creado);
        }

        return creados;
    }

    private String generarNombreAleatorio(Random rand) {
        String n = NOMBRES[rand.nextInt(NOMBRES.length)];
        String a = APELLIDOS[rand.nextInt(APELLIDOS.length)];
        return n + " " + a;
    }

    private boolean existeVisitante(String nombreVisitante) {
        for (RegistroVisita r : registrosVisitas) {
            if (r.getNombreVisitante().equals(nombreVisitante)) {
                return true;
            }
        }
        return false;
    }

    public Map<String, List<RegistroVisita>> obtenerTimelinePorVisitante() {
        LinkedHashMap<String, List<RegistroVisita>> mapa = new LinkedHashMap<>();
        for (RegistroVisita r : registrosVisitas) {
            mapa.computeIfAbsent(r.getNombreVisitante(), k -> new ArrayList<>()).add(r);
        }
        return mapa;
    }

    public String obtenerTimelineTexto() {
        StringBuilder sb = new StringBuilder();
        Map<String, List<RegistroVisita>> timeline = obtenerTimelinePorVisitante();
        for (Map.Entry<String, List<RegistroVisita>> e : timeline.entrySet()) {
            String visitante = e.getKey();
            List<RegistroVisita> regs = e.getValue();
            sb.append(visitante).append(":\n");
            int total = 0;
            for (RegistroVisita r : regs) {
                sb.append("  - ").append(r.getNombreAtraccion())
                  .append(" (").append(r.getTiempoEspera()).append(" min)\n");
                total += r.getTiempoEspera();
            }
            sb.append("  Tiempo total de espera: ").append(total).append(" min\n\n");
        }
        return sb.toString().trim();
    }

    public String listarRegistrosVisitas() {
        StringBuilder sb = new StringBuilder();
        for (RegistroVisita r : registrosVisitas) {
            sb.append(r.getNombreVisitante())
              .append(" ")
              .append(r.getNombreAtraccion())
              .append(" ")
              .append(r.getTiempoEspera())
              .append("\n");
        }
        return sb.toString().trim();
    }

    // Getters usados por GUI/Main
    public List<Atraccion> getAtracciones() {
        return new ArrayList<>(listaAtracciones);
    }

    public List<RegistroVisita> getRegistrosVisitas() {
        return new ArrayList<>(registrosVisitas);
    }

    public Atraccion getAtraccion(String nombre) {
        return atracciones.get(nombre);
    }

    public List<String> obtenerVisitantesPorAtraccion(String nombreAtraccion) {
        List<String> visitantes = new ArrayList<>();
        for (RegistroVisita r : registrosVisitas) {
            if (r.getNombreAtraccion().equals(nombreAtraccion)) {
                visitantes.add(r.getNombreVisitante());
            }
        }
        return visitantes;
    }

    public List<String> obtenerAtraccionesPorVisitante(String nombreVisitante) {
        List<String> atraccionesVisitadas = new ArrayList<>();
        for (RegistroVisita r : registrosVisitas) {
            if (r.getNombreVisitante().equals(nombreVisitante)) {
                atraccionesVisitadas.add(r.getNombreAtraccion());
            }
        }
        return atraccionesVisitadas;
    }
}
