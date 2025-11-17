package gestorparque;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una atracción del parque temático.
 * Almacena información sobre nombre, capacidad máxima, duración del recorrido
 * y los tiempos de espera registrados de los visitantes.
 * 
 * @author Nicolas Isaza
 * Saul Alejandro Pérez Estupiñán
 * Julian David Galindo Hernández
 * @version 1.0
 */
public class Atraccion implements Comparable<Atraccion> {

    // Atributos de la atracción
    private String nombre;
    private int capacidadMaxima;
    private int duracionRecorrido; // en minutos
    private List<Integer> tiemposEspera; // lista de tiempos de espera registrados

    /**
     * Constructor de la clase Atraccion.
     * Inicializa una atracción con sus características básicas.
     * 
     * @param nombre Nombre de la atracción
     * @param capacidadMaxima Capacidad máxima de personas
     * @param duracionRecorrido Duración promedio del recorrido en minutos
     */
    public Atraccion(String nombre, int capacidadMaxima, int duracionRecorrido) {
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.duracionRecorrido = duracionRecorrido;
        this.tiemposEspera = new ArrayList<>();
    }

    /**
     * Agrega un tiempo de espera al registro de la atracción.
     * 
     * @param tiempoEspera Tiempo de espera en minutos
     */
    public void agregarTiempoEspera(int tiempoEspera) {
        this.tiemposEspera.add(tiempoEspera);
    }

    /**
     * Calcula el promedio de tiempo de espera de la atracción.
     * Si no hay registros, retorna 0.
     * 
     * @return Promedio de tiempo de espera (entero)
     */
    public int calcularPromedioEspera() {
        if (tiemposEspera.isEmpty()) {
            return 0;
        }

        int suma = 0;
        for (int tiempo : tiemposEspera) {
            suma += tiempo;
        }

        return suma / tiemposEspera.size();
    }

    /**
     * Obtiene el número de visitas registradas.
     * 
     * @return Cantidad de registros de visitas
     */
    public int getCantidadVisitas() {
        return tiemposEspera.size();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getDuracionRecorrido() {
        return duracionRecorrido;
    }

    /**
     * Compara esta atracción con otra basándose en la duración del recorrido.
     * Permite ordenar las atracciones de menor a mayor duración.
     * 
     * @param otra Otra atracción a comparar
     * @return Valor negativo, cero o positivo según la comparación
     */
    @Override
    public int compareTo(Atraccion otra) {
        return Integer.compare(this.duracionRecorrido, otra.duracionRecorrido);
    }

    /**
     * Representación en cadena de la atracción.
     * 
     * @return String con formato "nombre capacidad duración"
     */
    @Override
    public String toString() {
        return nombre + " " + capacidadMaxima + " " + duracionRecorrido;
    }
}
