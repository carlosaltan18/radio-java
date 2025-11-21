package view;


import controller.RadioController;
import model.ListaReproduccion;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel específico para el modo Reproducción
 * @author Carlos Altan
 * @version 1.0
 */
public class PanelReproduccion extends JPanel {
    
    private RadioController controller;
    private RadioView vista;
    
    /**
     * Constructor del panel
     * @param controller Controlador del sistema
     * @param vista Vista principal
     */
    public PanelReproduccion(RadioController controller, RadioView vista) {
        this.controller = controller;
        this.vista = vista;
        inicializarComponentes();
    }
    
    /**
     * Inicializa los componentes del panel
     */
    private void inicializarComponentes() {
        setLayout(new GridBagLayout());
        setBackground(new Color(30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel lblTitulo = new JLabel("🎵 CONTROL DE REPRODUCCIÓN");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(255, 200, 200));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        add(lblTitulo, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        
        // Botón seleccionar lista
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        JButton btnSeleccionarLista = crearBoton("📂 Seleccionar Lista de Reproducción", new Color(140, 80, 100));
        btnSeleccionarLista.addActionListener(e -> seleccionarLista());
        add(btnSeleccionarLista, gbc);
        
        gbc.gridwidth = 1;
        
        // Sección de controles de canciones
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        JLabel lblControles = new JLabel("━━━ Controles de Reproducción ━━━");
        lblControles.setFont(new Font("Arial", Font.BOLD, 14));
        lblControles.setForeground(new Color(200, 180, 180));
        lblControles.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblControles, gbc);
        
        gbc.gridwidth = 1;
        
        // Botón canción anterior
        gbc.gridx = 0;
        gbc.gridy = 3;
        JButton btnAnterior = crearBoton("⏮ Anterior", new Color(100, 70, 120));
        btnAnterior.addActionListener(e -> {
            try {
                controller.cancionAnterior();
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnAnterior, gbc);
        
        // Botón play (decorativo)
        gbc.gridx = 1;
        JButton btnPlay = crearBoton("▶ Play", new Color(80, 140, 80));
        btnPlay.addActionListener(e -> {
            vista.mostrarMensaje("Reproduciendo canción actual");
        });
        add(btnPlay, gbc);
        
        // Botón canción siguiente
        gbc.gridx = 2;
        JButton btnSiguiente = crearBoton("Siguiente ⏭", new Color(100, 70, 120));
        btnSiguiente.addActionListener(e -> {
            try {
                controller.siguienteCancion();
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnSiguiente, gbc);
        
        // Botón ver todas las listas
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        JButton btnVerListas = crearBoton("📋 Ver Todas las Listas", new Color(80, 100, 120));
        btnVerListas.addActionListener(e -> mostrarTodasLasListas());
        add(btnVerListas, gbc);
    }
    
    /**
     * Permite seleccionar una lista de reproducción
     */
    private void seleccionarLista() {
        try {
            ArrayList<ListaReproduccion> listas = controller.getListasReproduccion();
            
            if (listas.isEmpty()) {
                vista.mostrarError("No hay listas de reproducción disponibles");
                return;
            }
            
            String[] nombresListas = new String[listas.size()];
            for (int i = 0; i < listas.size(); i++) {
                nombresListas[i] = (i + 1) + ". " + listas.get(i).toString();
            }
            
            String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione una lista de reproducción:",
                "Listas de Reproducción",
                JOptionPane.QUESTION_MESSAGE,
                null,
                nombresListas,
                nombresListas[0]
            );
            
            if (seleccion != null) {
                int indice = Integer.parseInt(seleccion.substring(0, 1)) - 1;
                controller.seleccionarLista(indice);
                vista.mostrarMensaje("Lista seleccionada: " + listas.get(indice).getNombre());
                vista.actualizarDisplay();
            }
        } catch (IllegalStateException | IllegalArgumentException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }
    
    /**
     * Muestra todas las listas de reproducción disponibles
     */
    private void mostrarTodasLasListas() {
        ArrayList<ListaReproduccion> listas = controller.getListasReproduccion();
        
        if (listas.isEmpty()) {
            vista.mostrarMensaje("No hay listas de reproducción disponibles");
            return;
        }
        
        StringBuilder info = new StringBuilder("LISTAS DE REPRODUCCIÓN DISPONIBLES:\n\n");
        
        for (int i = 0; i < listas.size(); i++) {
            ListaReproduccion lista = listas.get(i);
            info.append(String.format("%d. %s\n", i + 1, lista.getNombre()));
            info.append(String.format("   Canciones: %d\n", lista.getTamanio()));
            info.append("   ───────────────────────\n");
            
            for (int j = 0; j < lista.getTamanio(); j++) {
                info.append(String.format("   %d. %s\n", j + 1, lista.getCancion(j)));
            }
            info.append("\n");
        }
        
        JTextArea textArea = new JTextArea(info.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setBackground(new Color(240, 240, 240));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(450, 400));
        
        JOptionPane.showMessageDialog(this, scrollPane, 
            "Listas de Reproducción", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Crea un botón estilizado
     * @param texto Texto del botón
     * @param color Color de fondo
     * @return Botón configurado
     */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.brighter(), 2),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }
}