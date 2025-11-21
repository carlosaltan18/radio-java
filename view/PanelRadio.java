package view;


import controller.*;
import model.Emisora;
import javax.swing.*;
import java.awt.*;

/**
 * Panel específico para el modo Radio
 * @author Carlos Altan
 * @version 1.0
 */
public class PanelRadio extends JPanel {
    
    private RadioController controller;
    private RadioView vista;
    
    /**
     * Constructor del panel
     * @param controller Controlador del sistema
     * @param vista Vista principal
     */
    public PanelRadio(RadioController controller, RadioView vista) {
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
        JLabel lblTitulo = new JLabel("🔘 CONTROL DE RADIO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(200, 200, 255));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        add(lblTitulo, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Botón cambiar banda
        gbc.gridx = 0;
        gbc.gridy = 1;
        JButton btnCambiarBanda = crearBoton("Cambiar FM/AM", new Color(100, 80, 140));
        btnCambiarBanda.addActionListener(e -> {
            try {
                controller.cambiarBanda();
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnCambiarBanda, gbc);
        
        // Botón bajar frecuencia
        gbc.gridx = 1;
        JButton btnFreqMenos = crearBoton("◀ Frecuencia -", new Color(80, 100, 120));
        btnFreqMenos.addActionListener(e -> {
            try {
                controller.bajarFrecuencia();
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnFreqMenos, gbc);
        
        // Botón subir frecuencia
        gbc.gridx = 2;
        JButton btnFreqMas = crearBoton("Frecuencia + ▶", new Color(80, 100, 120));
        btnFreqMas.addActionListener(e -> {
            try {
                controller.subirFrecuencia();
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnFreqMas, gbc);
        
        // Sección de emisoras guardadas
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        JLabel lblEmisoras = new JLabel("━━━ Emisoras Guardadas ━━━");
        lblEmisoras.setFont(new Font("Arial", Font.BOLD, 14));
        lblEmisoras.setForeground(new Color(180, 180, 200));
        lblEmisoras.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblEmisoras, gbc);
        
        gbc.gridwidth = 1;
        
        // Botón guardar emisora
        gbc.gridx = 0;
        gbc.gridy = 3;
        JButton btnGuardar = crearBoton("💾 Guardar Emisora", new Color(60, 120, 80));
        btnGuardar.addActionListener(e -> guardarEmisora());
        add(btnGuardar, gbc);
        
        // Botón cargar emisora
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        JButton btnCargar = crearBoton("📻 Cargar Emisora", new Color(120, 80, 60));
        btnCargar.addActionListener(e -> cargarEmisora());
        add(btnCargar, gbc);
        
        gbc.gridwidth = 1;
        
        // Botón ver emisoras
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        JButton btnVerEmisoras = crearBoton("📋 Ver Lista de Emisoras", new Color(80, 80, 120));
        btnVerEmisoras.addActionListener(e -> mostrarEmisoras());
        add(btnVerEmisoras, gbc);
    }
    
    /**
     * Guarda la emisora actual en una posición
     */
    private void guardarEmisora() {
        try {
            String input = JOptionPane.showInputDialog(this, 
                "Ingrese la posición donde guardar (1-50):", 
                "Guardar Emisora", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (input != null && !input.trim().isEmpty()) {
                int posicion = Integer.parseInt(input.trim());
                controller.guardarEmisora(posicion);
                vista.mostrarMensaje("Emisora guardada en posición " + posicion);
                vista.actualizarDisplay();
            }
        } catch (NumberFormatException ex) {
            vista.mostrarError("Debe ingresar un número válido");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }
    
    /**
     * Carga una emisora guardada
     */
    private void cargarEmisora() {
        try {
            String input = JOptionPane.showInputDialog(this, 
                "Ingrese la posición a cargar (1-50):", 
                "Cargar Emisora", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (input != null && !input.trim().isEmpty()) {
                int posicion = Integer.parseInt(input.trim());
                controller.cargarEmisora(posicion);
                vista.mostrarMensaje("Emisora cargada desde posición " + posicion);
                vista.actualizarDisplay();
            }
        } catch (NumberFormatException ex) {
            vista.mostrarError("Debe ingresar un número válido");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }
    
    /**
     * Muestra la lista de emisoras guardadas
     */
    private void mostrarEmisoras() {
        Emisora[] emisoras = controller.getEmisorasGuardadas();
        StringBuilder lista = new StringBuilder("EMISORAS GUARDADAS:\n\n");
        
        boolean hayEmisoras = false;
        for (int i = 0; i < emisoras.length; i++) {
            if (emisoras[i] != null) {
                lista.append(String.format("Posición %d: %s\n", i + 1, emisoras[i]));
                hayEmisoras = true;
            }
        }
        
        if (!hayEmisoras) {
            lista.append("No hay emisoras guardadas.");
        }
        
        JTextArea textArea = new JTextArea(lista.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setBackground(new Color(240, 240, 240));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, scrollPane, 
            "Emisoras Guardadas", JOptionPane.INFORMATION_MESSAGE);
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
