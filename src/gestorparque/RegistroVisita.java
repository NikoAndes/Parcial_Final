package gestorparque;

/**
 * Clase que representa un registro de visita de un visitante a una atracción.
 * Almacena el nombre del visitante, la atracción visitada y el tiempo de espera.
 * 
 * @author Nicolas Isaza
 * Saul Alejandro Pérez Estupiñán
 * Julian David Galindo Hernández
 * @version 1.0
 */
public class RegistroVisita {

    // Atributos del registro
    private String nombreVisitante;
    private String nombreAtraccion;
    private int tiempoEspera; // en minutos

    /**
     * Constructor de la clase RegistroVisita.
     * 
     * @param nombreVisitante Nombre del visitante
     * @param nombreAtraccion Nombre de la atracción visitada
     * @param tiempoEspera Tiempo de espera en minutos
     */
    public RegistroVisita(String nombreVisitante, String nombreAtraccion, int tiempoEspera) {
        this.nombreVisitante = nombreVisitante;
        this.nombreAtraccion = nombreAtraccion;
        this.tiempoEspera = tiempoEspera;
    }

    // Getters
    public String getNombreVisitante() {
        return nombreVisitante;
    }

    public String getNombreAtraccion() {
        return nombreAtraccion;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }

    /**
     * Representación en cadena del registro de visita.
     * 
     * @return String con la información del registro
     */
    @Override
    public String toString() {
        return "Visitante: " + nombreVisitante + 
               ", Atracción: " + nombreAtraccion + 
               ", Tiempo de espera: " + tiempoEspera + " min";
    }
}
