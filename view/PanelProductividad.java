package view;

// ==================== PanelProductividad.java ====================

import controller.*;
import model.Viaje;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel específico para el modo Productividad (Clase A)
 * @author Carlos Altan
 * @version 1.0
 */
public class PanelProductividad extends JPanel {
    
    private RadioController controller;
    private RadioView vista;
    
    /**
     * Constructor del panel
     * @param controller Controlador del sistema
     * @param vista Vista principal
     */
    public PanelProductividad(RadioController controller, RadioView vista) {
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
        JLabel lblTitulo = new JLabel("📋 MODO PRODUCTIVIDAD - CLASE A");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(255, 255, 200));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(lblTitulo, gbc);
        
        // Subtítulo
        gbc.gridy = 1;
        JLabel lblSubtitulo = new JLabel("Planificación de Viajes");
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(200, 200, 180));
        add(lblSubtitulo, gbc);
        
        gbc.gridwidth = 1;
        
        // Sección de viajes
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        JLabel lblViajes = new JLabel("━━━ Gestión de Viajes ━━━");
        lblViajes.setFont(new Font("Arial", Font.BOLD, 14));
        lblViajes.setForeground(new Color(220, 220, 180));
        lblViajes.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblViajes, gbc);
        
        gbc.gridwidth = 1;
        
        // Botón planificar viaje
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JButton btnPlanificar = crearBoton("🗺️ Planificar Nuevo Viaje", new Color(100, 120, 80));
        btnPlanificar.addActionListener(e -> planificarViaje());
        add(btnPlanificar, gbc);
        
        // Botón ver viajes
        gbc.gridy = 4;
        JButton btnVerViajes = crearBoton("📅 Ver Viajes Planificados", new Color(80, 100, 120));
        btnVerViajes.addActionListener(e -> mostrarViajes());
        add(btnVerViajes, gbc);
        
        // Información adicional
        gbc.gridy = 5;
        JPanel panelInfo = new JPanel();
        panelInfo.setBackground(new Color(40, 40, 40));
        panelInfo.setBorder(BorderFactory.createLineBorder(new Color(100, 120, 80), 2));
        panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
        
        JLabel lblInfo1 = new JLabel("  ℹ️ Función exclusiva de Clase A");
        lblInfo1.setFont(new Font("Arial", Font.ITALIC, 11));
        lblInfo1.setForeground(new Color(180, 180, 160));
        
        JLabel lblInfo2 = new JLabel("  Planifique sus viajes con destino, fecha y hora");
        lblInfo2.setFont(new Font("Arial", Font.ITALIC, 11));
        lblInfo2.setForeground(new Color(180, 180, 160));
        
        panelInfo.add(Box.createVerticalStrut(5));
        panelInfo.add(lblInfo1);
        panelInfo.add(lblInfo2);
        panelInfo.add(Box.createVerticalStrut(5));
        
        add(panelInfo, gbc);
    }
    
    /**
     * Permite planificar un nuevo viaje
     */
    private void planificarViaje() {
        try {
            JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel lblDestino = new JLabel("Destino:");
            JTextField txtDestino = new JTextField(20);
            
            JLabel lblFecha = new JLabel("Fecha (dd/mm/aaaa):");
            JTextField txtFecha = new JTextField(20);
            
            JLabel lblHora = new JLabel("Hora (HH:MM):");
            JTextField txtHora = new JTextField(20);
            
            panel.add(lblDestino);
            panel.add(txtDestino);
            panel.add(lblFecha);
            panel.add(txtFecha);
            panel.add(lblHora);
            panel.add(txtHora);
            
            int resultado = JOptionPane.showConfirmDialog(
                this, 
                panel, 
                "Planificar Viaje",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            
            if (resultado == JOptionPane.OK_OPTION) {
                String destino = txtDestino.getText().trim();
                String fecha = txtFecha.getText().trim();
                String hora = txtHora.getText().trim();
                
                controller.planificarViaje(destino, fecha, hora);
                vista.mostrarMensaje("Viaje planificado exitosamente:\n" + 
                    destino + " - " + fecha + " a las " + hora);
                vista.actualizarDisplay();
            }
        } catch (IllegalStateException | IllegalArgumentException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }
    
    /**
     * Muestra la lista de viajes planificados
     */
    private void mostrarViajes() {
        ArrayList<Viaje> viajes = controller.getViajes();
        
        if (viajes.isEmpty()) {
            vista.mostrarMensaje("No hay viajes planificados");
            return;
        }
        
        StringBuilder lista = new StringBuilder("VIAJES PLANIFICADOS:\n\n");
        for (int i = 0; i < viajes.size(); i++) {
            Viaje viaje = viajes.get(i);
            lista.append(String.format("%d. %s\n", i + 1, viaje));
            lista.append("   ───────────────────────\n");
        }
        
        JTextArea textArea = new JTextArea(lista.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setBackground(new Color(240, 240, 240));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, scrollPane, 
            "Viajes Planificados", JOptionPane.INFORMATION_MESSAGE);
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
