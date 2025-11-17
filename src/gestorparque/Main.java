package gestorparque;

import java.io.*;
import java.util.Scanner;

/**
 * Clase principal para ejecutar el gestor de parque temático desde consola.
 * Lee datos de entrada desde un archivo o consola, procesa comandos y muestra resultados.
 * 
 * @author Nicolas Isaza
 * Saul Alejandro Pérez Estupiñán
 * Julian David Galindo Hernández
 * @version 1.0
 */
public class Main {

    /**
     * Método principal de ejecución.
     * 
     * @param args Argumentos de línea de comandos (opcional: nombre del archivo de entrada)
     */
    public static void main(String[] args) {
        Scanner scanner;

        // Determinar fuente de entrada
        if (args.length > 0) {
            // Leer desde archivo especificado
            try {
                scanner = new Scanner(new File(args[0]));
                System.out.println("Leyendo datos desde archivo: " + args[0]);
                System.out.println("============================================");
            } catch (FileNotFoundException e) {
                System.err.println("Error: No se encontró el archivo " + args[0]);
                return;
            }
        } else {
            // Leer desde consola
            scanner = new Scanner(System.in);
            System.out.println("Gestor de Parque Temático - Modo Consola");
            System.out.println("Ingrese los datos:");
        }

        try {
            ejecutarGestor(scanner);
        } catch (Exception e) {
            System.err.println("Error durante la ejecución: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    /**
     * Ejecuta el gestor de parque procesando la entrada y comandos.
     * 
     * @param scanner Scanner para leer los datos de entrada
     */
    private static void ejecutarGestor(Scanner scanner) {
        GestorParque gestor = new GestorParque();

        // Leer número de atracciones
        int numAtracciones = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        // Leer datos de atracciones
        for (int i = 0; i < numAtracciones; i++) {
            String linea = scanner.nextLine();
            String[] partes = linea.split(",");

            String nombre = partes[0].trim();
            int capacidad = Integer.parseInt(partes[1].trim());
            int duracion = Integer.parseInt(partes[2].trim());

            gestor.agregarAtraccion(nombre, capacidad, duracion);
        }

        // Leer número de registros de visitas
        int numRegistros = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        // Leer registros de visitas
        for (int i = 0; i < numRegistros; i++) {
            String linea = scanner.nextLine();
            String[] partes = linea.split(",");

            String nombreVisitante = partes[0].trim();
            String nombreAtraccion = partes[1].trim();
            int tiempoEspera = Integer.parseInt(partes[2].trim());

            gestor.agregarRegistroVisita(nombreVisitante, nombreAtraccion, tiempoEspera);
        }

        // Procesar comandos
        while (scanner.hasNextLine()) {
            String comando = scanner.nextLine().trim();

            // Verificar fin de entrada
            if (comando.equals("*")) {
                break;
            }

            procesarComando(gestor, comando);
        }
    }

    /**
     * Procesa un comando individual y muestra el resultado.
     * 
     * @param gestor Instancia del gestor de parque
     * @param comando Comando a procesar
     */
    private static void procesarComando(GestorParque gestor, String comando) {
        String[] partes = comando.split(" ", 2);
        String tipoComando = partes[0].toUpperCase();

        switch (tipoComando) {
            case "LISTAR":
                System.out.println(gestor.listarAtracciones());
                break;

            case "CONSULTAR":
                if (partes.length > 1) {
                    String nombreAtraccion = partes[1].trim();
                    System.out.println(gestor.consultarAtraccion(nombreAtraccion));
                    java.util.List<String> visitantes = gestor.obtenerVisitantesPorAtraccion(nombreAtraccion);
                    if (visitantes.isEmpty()) {
                        System.out.println("0 visitantes");
                    } else {
                        for (String v : visitantes) {
                            System.out.println(v);
                        }
                    }
                } else {
                    System.out.println("Error: Debe especificar el nombre de la atracción");
                }
                break;

            case "SIMULAR":
                System.out.println(gestor.simularConcurrente());
                break;

            case "SIMULAR_EXPORTAR":
            case "SIMULAR_EXPORT":
                if (partes.length > 1) {
                    String ruta = partes[1].trim();
                    System.out.println(gestor.simularConcurrente());
                    try {
                        gestor.exportarSimulacionCSV(new File(ruta));
                        System.out.println("Simulación exportada a: " + ruta);
                    } catch (IOException e) {
                        System.out.println("Error al exportar CSV: " + e.getMessage());
                    }
                } else {
                    System.out.println("Error: especificar ruta para exportar. Ej: SIMULAR_EXPORTAR salida.csv");
                }
                break;

            case "IMPORTAR":
                if (partes.length > 1) {
                    String ruta = partes[1].trim();
                    try {
                        gestor.importarDesdeCSV(new File(ruta));
                        System.out.println("Datos importados desde: " + ruta);
                    } catch (IOException e) {
                        System.out.println("Error al importar: " + e.getMessage());
                    }
                } else {
                    System.out.println("Error: especificar archivo a importar. Ej: IMPORTAR entrada_ejemplo.csv");
                }
                break;

            case "AGREGAR_VISITA":
            case "AGREGAR":
                if (partes.length > 1) {
                    String data = partes[1];
                    String[] p = data.split(",");
                    if (p.length >= 3) {
                        String nombreVisitante = p[0].trim();
                        String nombreAtraccion = p[1].trim();
                        try {
                            int tiempo = Integer.parseInt(p[2].trim());
                            gestor.agregarRegistroVisita(nombreVisitante, nombreAtraccion, tiempo);
                            System.out.println("OK");
                        } catch (NumberFormatException e) {
                            System.out.println("Error: tiempo inválido");
                        }
                    } else {
                        System.out.println("Error: formato AGREGAR nombre,atraccion,tiempo");
                    }
                } else {
                    System.out.println("Error: formato AGREGAR nombre,atraccion,tiempo");
                }
                break;

            case "GENERAR_ALEATORIO":
            case "GENERAR":
                if (partes.length > 1) {
                    try {
                        int n = Integer.parseInt(partes[1].trim());
                        java.util.List<RegistroVisita> creados = gestor.generarVisitantesAleatorios(n, 5, 30);
                        for (RegistroVisita r : creados) {
                            System.out.println(r.getNombreVisitante() + " " + r.getNombreAtraccion() + " " + r.getTiempoEspera());
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: número inválido");
                    }
                } else {
                    System.out.println("Error: especificar cantidad a generar, p. ej. GENERAR_ALEATORIO 10");
                }
                break;

            case "VISITAS":
                String todas = gestor.listarRegistrosVisitas();
                if (todas.isEmpty()) {
                    System.out.println("No hay visitas registradas.");
                } else {
                    System.out.println(todas);
                }
                break;

            default:
                if (!comando.isEmpty()) {
                    System.out.println("Comando no reconocido: " + comando);
                }
                break;
        }
    }
}
