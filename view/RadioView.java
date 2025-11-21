package view;


import controller.RadioController;
import javax.swing.*;
import java.awt.*;

/**
 * Vista principal del sistema de radio.
 * Implementa la interfaz gráfica usando Java Swing con patrón MVC.
 * 
* @author Carlos Altan
 * @version 1.0
 */
public class RadioView extends JFrame {
    
    private RadioController controller;
    private JPanel panelPrincipal;
    private JTextArea displayEstado;
    private JPanel panelModos;
    
    // Paneles para cada modo
    private PanelRadio panelRadio;
    private PanelReproduccion panelReproduccion;
    private PanelTelefono panelTelefono;
    private PanelProductividad panelProductividad;
    
    /**
     * Constructor de la vista
     * @param controller Controlador del sistema
     */
    public RadioView(RadioController controller) {
        this.controller = controller;
        configurarVentana();
        inicializarComponentes();
    }
    
    /**
     * Configura las propiedades de la ventana principal
     */
    private void configurarVentana() {
        setTitle("Mercedes-Benz Clase A - Sistema de Radio");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    /**
     * Inicializa todos los componentes de la interfaz
     */
    private void inicializarComponentes() {
        panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(new Color(20, 20, 20));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel superior con controles generales
        panelPrincipal.add(crearMenuSuperior(), BorderLayout.NORTH);
        
        // Panel central con display
        panelPrincipal.add(crearPanelDisplay(), BorderLayout.CENTER);
        
        // Panel inferior con modos
        panelPrincipal.add(crearPanelModos(), BorderLayout.SOUTH);
        
        add(panelPrincipal);
        actualizarDisplay();
    }
    
    /**
     * Crea el menú superior con controles de encendido y volumen
     * @return Panel con controles superiores
     */
    private JPanel crearMenuSuperior() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Panel izquierdo - Logo
        JPanel panelLogo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelLogo.setBackground(new Color(30, 30, 30));
        JLabel lblLogo = new JLabel("⭐ MERCEDES-BENZ");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 18));
        lblLogo.setForeground(new Color(200, 200, 200));
        panelLogo.add(lblLogo);
        
        // Panel central - Controles de poder y volumen
        JPanel panelControles = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelControles.setBackground(new Color(30, 30, 30));
        
        JButton btnEncender = crearBoton("⚡ ENCENDER", new Color(0, 150, 0));
        btnEncender.addActionListener(e -> {
            controller.encender();
            actualizarDisplay();
        });
        
        JButton btnApagar = crearBoton("⭘ APAGAR", new Color(150, 0, 0));
        btnApagar.addActionListener(e -> {
            controller.apagar();
            actualizarDisplay();
        });
        
        JButton btnVolMenos = crearBoton("🔉 VOL -", new Color(60, 60, 80));
        btnVolMenos.addActionListener(e -> {
            try {
                controller.bajarVolumen();
                actualizarDisplay();
            } catch (IllegalStateException ex) {
                mostrarError(ex.getMessage());
            }
        });
        
        JButton btnVolMas = crearBoton("🔊 VOL +", new Color(60, 60, 80));
        btnVolMas.addActionListener(e -> {
            try {
                controller.subirVolumen();
                actualizarDisplay();
            } catch (IllegalStateException ex) {
                mostrarError(ex.getMessage());
            }
        });
        
        panelControles.add(btnEncender);
        panelControles.add(btnApagar);
        panelControles.add(btnVolMenos);
        panelControles.add(btnVolMas);
        
        panel.add(panelLogo, BorderLayout.WEST);
        panel.add(panelControles, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Crea el panel del display principal
     * @return Panel con el área de texto del display
     */
    private JPanel crearPanelDisplay() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 20));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        
        displayEstado = new JTextArea();
        displayEstado.setEditable(false);
        displayEstado.setFont(new Font("Courier New", Font.PLAIN, 14));
        displayEstado.setBackground(new Color(10, 25, 10));
        displayEstado.setForeground(new Color(0, 255, 100));
        displayEstado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scroll = new JScrollPane(displayEstado);
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Crea el panel con los botones de modos y paneles específicos
     * @return Panel con controles de modos
     */
    private JPanel crearPanelModos() {
        JPanel panelContainer = new JPanel(new BorderLayout(5, 5));
        panelContainer.setBackground(new Color(20, 20, 20));
        
        // Panel de botones de modo
        JPanel panelBotonesModo = new JPanel(new GridLayout(1, 4, 10, 0));
        panelBotonesModo.setBackground(new Color(20, 20, 20));
        panelBotonesModo.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));
        
        JButton btnModoRadio = crearBotonModo("📻 RADIO", new Color(80, 60, 120));
        btnModoRadio.addActionListener(e -> cambiarModo("RADIO"));
        
        JButton btnModoReproduccion = crearBotonModo("🎵 REPRODUCCIÓN", new Color(120, 60, 80));
        btnModoReproduccion.addActionListener(e -> cambiarModo("REPRODUCCION"));
        
        JButton btnModoTelefono = crearBotonModo("📞 TELÉFONO", new Color(60, 100, 120));
        btnModoTelefono.addActionListener(e -> cambiarModo("TELEFONO"));
        
        JButton btnModoProductividad = crearBotonModo("📋 PRODUCTIVIDAD", new Color(100, 120, 60));
        btnModoProductividad.addActionListener(e -> cambiarModo("PRODUCTIVIDAD"));
        
        panelBotonesModo.add(btnModoRadio);
        panelBotonesModo.add(btnModoReproduccion);
        panelBotonesModo.add(btnModoTelefono);
        panelBotonesModo.add(btnModoProductividad);
        
        // Panel de modos (CardLayout)
        panelModos = new JPanel(new CardLayout());
        panelModos.setBackground(new Color(30, 30, 30));
        panelModos.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        panelRadio = new PanelRadio(controller, this);
        panelReproduccion = new PanelReproduccion(controller, this);
        panelTelefono = new PanelTelefono(controller, this);
        panelProductividad = new PanelProductividad(controller, this);
        
        panelModos.add(panelRadio, "RADIO");
        panelModos.add(panelReproduccion, "REPRODUCCION");
        panelModos.add(panelTelefono, "TELEFONO");
        panelModos.add(panelProductividad, "PRODUCTIVIDAD");
        
        panelContainer.add(panelBotonesModo, BorderLayout.NORTH);
        panelContainer.add(panelModos, BorderLayout.CENTER);
        
        return panelContainer;
    }
    
    /**
     * Cambia el modo activo del radio
     * @param modo Modo a activar
     */
    private void cambiarModo(String modo) {
        try {
            controller.cambiarModo(modo);
            CardLayout cl = (CardLayout) panelModos.getLayout();
            cl.show(panelModos, modo);
            actualizarDisplay();
        } catch (IllegalStateException ex) {
            mostrarError(ex.getMessage());
        }
    }
    
    /**
     * Actualiza el display con el estado actual del radio
     */
    public void actualizarDisplay() {
        displayEstado.setText(controller.getEstado());
    }
    
    /**
     * Muestra un mensaje de error al usuario
     * @param mensaje Mensaje a mostrar
     */
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Muestra un mensaje de información al usuario
     * @param mensaje Mensaje a mostrar
     */
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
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
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }
    
    /**
     * Crea un botón de modo estilizado
     * @param texto Texto del botón
     * @param color Color de fondo
     * @return Botón configurado
     */
    private JButton crearBotonModo(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.brighter(), 2),
            BorderFactory.createEmptyBorder(10, 5, 10, 5)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }
}