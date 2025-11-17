package gestorparque;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;

/**
 * Interfaz gráfica (GUI) para el sistema gestor de parque temático.
 * Permite listar, consultar y simular las atracciones mediante una interfaz intuitiva.
 * Implementa Swing con diseño moderno y funcionalidades mejoradas.
 * 
 * @author Nicolas Isaza
 * Saul Alejandro Pérez Estupiñán
 * Julian David Galindo Hernández
 * @version 2.1
 */
public class GestorParqueGUI extends JFrame {
    private GestorParque gestor;
    private JTextArea areaResultados;
    private JComboBox<String> comboAtraccion;
    private JButton botonListar, botonConsultar, botonSimular, botonLimpiar;
    private JLabel labelTitulo, labelSeleccionar;
    private JPanel panelPrincipal;
    private JTextField txtVisitante;
    private JSpinner spinnerTiempo;
    private JButton botonAgregarVisita;
    private JSpinner spinnerGenerar;
    private JButton botonGenerarAleatorios;
    private JButton botonImportarCSV;
    private JButton botonExportarSimulacion;

    /**
     * Constructor que inicializa la GUI con el gestor de parque.
     * 
     * @param gestor Instancia del GestorParque
     */
    public GestorParqueGUI(GestorParque gestor) {
        this.gestor = gestor;
        inicializarVentana();
        inicializarComponentes();
        cargarDatos();
    }

    /**
     * Inicializa propiedades generales de la ventana.
     */
    private void inicializarVentana() {
        setTitle("Gestor de Parque Temático - Sistema UMNG");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        setMinimumSize(new Dimension(700, 500));
    }

    /**
     * Inicializa todos los componentes gráficos de la interfaz.
     */
    private void inicializarComponentes() {
        panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(240, 248, 255));

        JPanel panelTitulo = crearPanelTitulo();
        JPanel panelControl = crearPanelControl();

        // Crear panel superior vertical para evitar sobreescritura en BorderLayout.NORTH
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        panelSuperior.setOpaque(false);
        panelSuperior.add(panelTitulo);
        panelSuperior.add(Box.createRigidArea(new Dimension(0,8)));
        panelSuperior.add(panelControl);

        JPanel panelContenido = crearPanelContenido();
        JPanel panelBotones = crearPanelBotones();

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    /**
     * Crea el panel de título con información del sistema.
     * 
     * @return JPanel configurado con título
     */
    private JPanel crearPanelTitulo() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(70, 130, 180));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));
        panel.setOpaque(true);

        labelTitulo = new JLabel("Gestor Inteligente de Atracciones - UMNG");
        labelTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        labelTitulo.setForeground(Color.WHITE);

        JLabel labelInfo = new JLabel("Sistema de gestión de parque temático - Programación III");
        labelInfo.setFont(new Font("Arial", Font.ITALIC, 12));
        labelInfo.setForeground(new Color(200, 220, 240));

        panel.add(labelTitulo, BorderLayout.NORTH);
        panel.add(labelInfo, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Crea el panel de control con opciones de selección.
     * 
     * @return JPanel configurado con controles
     */
    private JPanel crearPanelControl() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(new LineBorder(new Color(180, 180, 180), 1));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        fila1.setOpaque(false);
        labelSeleccionar = new JLabel("Seleccionar Atracción:");
        labelSeleccionar.setFont(new Font("Arial", Font.BOLD, 12));

        comboAtraccion = new JComboBox<>();
        comboAtraccion.setFont(new Font("Arial", Font.PLAIN, 12));
        comboAtraccion.setPreferredSize(new Dimension(250, 30));

        fila1.add(labelSeleccionar);
        fila1.add(comboAtraccion);

        // Segunda fila: agregar visita manual
        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        fila2.setOpaque(false);

        JLabel lblVisitante = new JLabel("Visitante:");
        txtVisitante = new JTextField();
        txtVisitante.setPreferredSize(new Dimension(160, 26));

        JLabel lblTiempo = new JLabel("Espera:");
        spinnerTiempo = new JSpinner(new SpinnerNumberModel(5, 0, 500, 1));
        spinnerTiempo.setPreferredSize(new Dimension(60, 26));

        botonAgregarVisita = new JButton("Agregar Visita");
        botonAgregarVisita.setFont(new Font("Arial", Font.BOLD, 12));
        botonAgregarVisita.setBackground(new Color(52, 152, 219));
        botonAgregarVisita.setForeground(Color.WHITE);
        botonAgregarVisita.setFocusPainted(false);
        botonAgregarVisita.addActionListener(e -> {
            String nombre = txtVisitante.getText().trim();
            String atrSeleccionada = (String) comboAtraccion.getSelectedItem();
            int tiempo = (Integer) spinnerTiempo.getValue();
            if (nombre.isEmpty() || atrSeleccionada == null) {
                JOptionPane.showMessageDialog(this, "Ingrese nombre y seleccione atracción.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            gestor.agregarRegistroVisita(nombre, atrSeleccionada, tiempo);
            txtVisitante.setText("");
            // Mostrar confirmación y actualizar área
            areaResultados.setText("Visita registrada: " + nombre + " -> " + atrSeleccionada + " (" + tiempo + " min)");
            areaResultados.setCaretPosition(0);
        });

        fila2.add(lblVisitante);
        fila2.add(txtVisitante);
        fila2.add(lblTiempo);
        fila2.add(spinnerTiempo);
        fila2.add(botonAgregarVisita);

        // Tercera fila: generar aleatorios
        JPanel fila3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        fila3.setOpaque(false);
        JLabel lblGen = new JLabel("Generar aleatorios:");
        spinnerGenerar = new JSpinner(new SpinnerNumberModel(5, 1, 1000, 1));
        spinnerGenerar.setPreferredSize(new Dimension(70, 26));
        botonGenerarAleatorios = new JButton("Generar");
        botonGenerarAleatorios.setFont(new Font("Arial", Font.BOLD, 12));
        botonGenerarAleatorios.setBackground(new Color(46, 204, 113));
        botonGenerarAleatorios.setForeground(Color.WHITE);
        botonGenerarAleatorios.setFocusPainted(false);
        botonGenerarAleatorios.addActionListener(e -> {
            int n = (Integer) spinnerGenerar.getValue();
            List<RegistroVisita> creados = gestor.generarVisitantesAleatorios(n, 5, 30);
            StringBuilder sb = new StringBuilder();
            sb.append("Se generaron ").append(creados.size()).append(" visitas (nombres reales):\n");
            for (RegistroVisita r : creados) {
                sb.append(r.getNombreVisitante()).append(" -> ").append(r.getNombreAtraccion())
                  .append(" (").append(r.getTiempoEspera()).append(" min)\n");
            }
            sb.append("\nNota: al presionar SIMULAR se mostrará también el timeline por visitante.\n");
            areaResultados.setText(sb.toString());
            areaResultados.setCaretPosition(0);
        });

        fila3.add(lblGen);
        fila3.add(spinnerGenerar);
        fila3.add(botonGenerarAleatorios);

        panel.add(fila1);
        panel.add(fila2);
        panel.add(fila3);

        return panel;
    }

    /**
     * Crea el panel de contenido con el área de resultados.
     * 
     * @return JPanel configurado con área de texto
     */
    private JPanel crearPanelContenido() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new TitledBorder(
            new LineBorder(new Color(180, 180, 180), 1),
            "Resultados",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12)
        ));
        panel.setBackground(Color.WHITE);

        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 12)); // monoespaciada para tablas
        areaResultados.setBackground(new Color(255, 255, 255));
        areaResultados.setLineWrap(false); // mantener columnas alineadas
        areaResultados.setWrapStyleWord(false);
        areaResultados.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(areaResultados);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel inferior con botones de acción.
     * 
     * @return JPanel configurado con botones
     */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new GridLayout(1, 6, 10, 0)); // aumentado a 6 botones
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));

        // Botón Listar
        botonListar = crearBoton("Listar Atracciones", new Color(52, 152, 219));
        botonListar.addActionListener(e -> mostrarListado());

        // Botón Consultar
        botonConsultar = crearBoton("Consultar", new Color(46, 204, 113));
        botonConsultar.addActionListener(e -> consultarSeleccionada());

        // Botón Simular
        botonSimular = crearBoton("Simular", new Color(241, 196, 15));
        botonSimular.addActionListener(e -> mostrarSimulacion());

        // Botón Limpiar
        botonLimpiar = crearBoton("Limpiar", new Color(231, 76, 60));
        botonLimpiar.addActionListener(e -> limpiarResultados());

        // Nuevo: Importar CSV
        botonImportarCSV = crearBoton("Importar CSV", new Color(149, 165, 166));
        botonImportarCSV.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            int res = fc.showOpenDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                try {
                    gestor.importarDesdeCSV(f);
                    cargarDatos();
                    areaResultados.setText("Datos importados desde: " + f.getName());
                    JOptionPane.showMessageDialog(this, "Importación completada.", "OK", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error al importar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Nuevo: Exportar simulación a CSV
        botonExportarSimulacion = crearBoton("Exportar Simulación", new Color(52, 73, 94));
        botonExportarSimulacion.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            int res = fc.showSaveDialog(this);
            if (res == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                try {
                    // Genera eventos si no existen y exporta
                    gestor.exportarSimulacionCSV(f);
                    areaResultados.setText("Simulación exportada a: " + f.getName());
                    JOptionPane.showMessageDialog(this, "Exportación completada.", "OK", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panel.add(botonListar);
        panel.add(botonConsultar);
        panel.add(botonSimular);
        panel.add(botonLimpiar);
        panel.add(botonImportarCSV);
        panel.add(botonExportarSimulacion);

        return panel;
    }

    /**
     * Crea un botón con estilos personalizados.
     * 
     * @param texto Texto del botón
     * @param color Color de fondo
     * @return JButton configurado
     */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(150, 40));

        // Efecto hover
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(color.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(color);
            }
        });

        return boton;
    }

    /**
     * Carga las atracciones disponibles en el combo box.
     */
    private void cargarDatos() {
        comboAtraccion.removeAllItems();
        for (Atraccion atr : gestor.getAtracciones()) {
            comboAtraccion.addItem(atr.getNombre());
        }
        if (comboAtraccion.getItemCount() > 0) {
            comboAtraccion.setSelectedIndex(0);
        }
    }

    /**
     * Muestra el listado completo de atracciones ordenadas por duración
     * en formato tabular con encabezados y promedio de espera.
     */
    private void mostrarListado() {
        List<Atraccion> lista = gestor.getAtracciones();
        List<Atraccion> ordenada = new ArrayList<>(lista);
        Collections.sort(ordenada); // ordena por duración (Comparable)

        StringBuilder sb = new StringBuilder();
        sb.append("---------------------------------------------------------------\n");
        sb.append(String.format("%-32s %10s %12s %15s\n", "Nombre", "Capacidad", "Duración", "Promedio"));
        sb.append("---------------------------------------------------------------\n");

        for (Atraccion a : ordenada) {
            String nombre = a.getNombre();
            int cap = a.getCapacidadMaxima();
            int dur = a.getDuracionRecorrido();
            int prom = a.calcularPromedioEspera();
            sb.append(String.format("%-32s %10d %12d %15d\n", nombre, cap, dur, prom));
        }

        sb.append("---------------------------------------------------------------\n");

        // Añadir lista de registros de visitas al final
        sb.append("\nRegistros de visitas (nombre atraccion tiempo):\n");
        String visitas = gestor.listarRegistrosVisitas();
        if (visitas.isEmpty()) {
            sb.append("No hay visitas registradas.\n");
        } else {
            sb.append(visitas).append("\n");
        }

        areaResultados.setText(sb.toString());
        areaResultados.setCaretPosition(0);
    }

    /**
     * Consulta y muestra información de la atracción seleccionada,
     * incluyendo la lista de visitantes que se han subido a esa atracción.
     * (cada visitante con nombre y tiempo de espera)
     */
    private void consultarSeleccionada() {
        String nombre = (String) comboAtraccion.getSelectedItem();
        if (nombre == null) {
            areaResultados.setText("No hay atracciones disponibles.");
            return;
        }

        Atraccion atr = gestor.getAtraccion(nombre);
        if (atr == null) {
            areaResultados.setText("Atracción no encontrada: " + nombre);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("Información de la atracción\n");
        sb.append("========================================\n");
        sb.append(String.format("%-20s: %s\n", "Nombre", atr.getNombre()));
        sb.append(String.format("%-20s: %d personas\n", "Capacidad máxima", atr.getCapacidadMaxima()));
        sb.append(String.format("%-20s: %d minutos\n", "Duración recorrido", atr.getDuracionRecorrido()));
        sb.append(String.format("%-20s: %d minutos\n", "Promedio espera", atr.calcularPromedioEspera()));
        sb.append(String.format("%-20s: %d registros\n", "Número de registros", atr.getCantidadVisitas()));
        sb.append("----------------------------------------\n");

        // Lista de visitantes con tiempos
        sb.append("Visitantes (nombre - tiempo espera):\n");
        List<RegistroVisita> registros = gestor.getRegistrosVisitas();
        boolean found = false;
        for (RegistroVisita r : registros) {
            if (r.getNombreAtraccion().equals(atr.getNombre())) {
                sb.append("  ").append(r.getNombreVisitante()).append(" - ").append(r.getTiempoEspera()).append(" min\n");
                found = true;
            }
        }
        if (!found) {
            sb.append("  No hay visitantes registrados.\n");
        }

        sb.append("========================================\n");

        areaResultados.setText(sb.toString());
        areaResultados.setCaretPosition(0);
    }

    /**
     * Muestra la simulación de apertura y cierre de atracciones (secuencial y concurrente).
     * Ahora la simulación concurrente incluye al final el TIMELINE POR VISITANTE generado.
     */
    private void mostrarSimulacion() {
        String secuencial = gestor.simularAperturaCierre();
        String concurrente = gestor.simularConcurrente(); // incluye timeline

        StringBuilder output = new StringBuilder();
        output.append("SIMULACIÓN SECUENCIAL\n");
        output.append("------------------------------------------------\n");
        output.append(secuencial).append("\n\n");
        output.append("SIMULACIÓN CONCURRENTE (incluye timeline)\n");
        output.append("------------------------------------------------\n");
        output.append(concurrente).append("\n");

        areaResultados.setText(output.toString());
        areaResultados.setCaretPosition(0);
    }

    /**
     * Limpia el área de resultados.
     */
    private void limpiarResultados() {
        areaResultados.setText("");
    }

    /**
     * Punto de entrada para iniciar la GUI con datos de ejemplo.
     */
    public static void main(String[] args) {
        GestorParque gestor = new GestorParque();

        // Cargar datos de ejemplo
        gestor.agregarAtraccion("Montaña Rusa", 50, 15);
        gestor.agregarAtraccion("Casa del Terror", 30, 10);
        gestor.agregarAtraccion("Rueda de la Fortuna", 40, 12);
        gestor.agregarAtraccion("Carrusel Antiguo", 35, 8);

        // Datos de visitas
        gestor.agregarRegistroVisita("Juan", "Montaña Rusa", 25);
        gestor.agregarRegistroVisita("Ana", "Casa del Terror", 15);
        gestor.agregarRegistroVisita("Pedro", "Montaña Rusa", 30);
        gestor.agregarRegistroVisita("María", "Rueda de la Fortuna", 20);
        gestor.agregarRegistroVisita("Luis", "Casa del Terror", 10);
        gestor.agregarRegistroVisita("Carlos", "Carrusel Antiguo", 12);

        SwingUtilities.invokeLater(() -> {
            GestorParqueGUI gui = new GestorParqueGUI(gestor);
            gui.setVisible(true);
        });
    }
}
