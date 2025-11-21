package view;

import controller.RadioController;
import model.Contacto;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel específico para el modo Teléfono
 * @author Carlos Altan
 * @version 1.0
 */
public class PanelTelefono extends JPanel {
    
    private RadioController controller;
    private RadioView vista;
    
    /**
     * Constructor del panel
     * @param controller Controlador del sistema
     * @param vista Vista principal
     */
    public PanelTelefono(RadioController controller, RadioView vista) {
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
        JLabel lblTitulo = new JLabel("📞 CONTROL DE TELÉFONO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(200, 255, 255));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(lblTitulo, gbc);
        
        gbc.gridwidth = 1;
        
        // Sección de conexión
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        JLabel lblConexion = new JLabel("━━━ Conexión ━━━");
        lblConexion.setFont(new Font("Arial", Font.BOLD, 14));
        lblConexion.setForeground(new Color(180, 200, 200));
        lblConexion.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblConexion, gbc);
        
        gbc.gridwidth = 1;
        
        // Botón conectar
        gbc.gridx = 0;
        gbc.gridy = 2;
        JButton btnConectar = crearBoton("📱 Conectar Teléfono", new Color(60, 120, 100));
        btnConectar.addActionListener(e -> {
            try {
                controller.conectarTelefono();
                vista.mostrarMensaje("Teléfono conectado exitosamente");
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnConectar, gbc);
        
        // Botón desconectar
        gbc.gridx = 1;
        JButton btnDesconectar = crearBoton("📴 Desconectar", new Color(120, 60, 60));
        btnDesconectar.addActionListener(e -> {
            try {
                controller.desconectarTelefono();
                vista.mostrarMensaje("Teléfono desconectado");
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnDesconectar, gbc);
        
        // Sección de llamadas
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JLabel lblLlamadas = new JLabel("━━━ Llamadas ━━━");
        lblLlamadas.setFont(new Font("Arial", Font.BOLD, 14));
        lblLlamadas.setForeground(new Color(180, 200, 200));
        lblLlamadas.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblLlamadas, gbc);
        
        gbc.gridwidth = 1;
        
        // Botón ver contactos
        gbc.gridx = 0;
        gbc.gridy = 4;
        JButton btnVerContactos = crearBoton("📋 Ver Contactos", new Color(80, 100, 120));
        btnVerContactos.addActionListener(e -> mostrarContactos());
        add(btnVerContactos, gbc);
        
        // Botón llamar
        gbc.gridx = 1;
        JButton btnLlamar = crearBoton("📞 Llamar Contacto", new Color(60, 140, 80));
        btnLlamar.addActionListener(e -> llamarContacto());
        add(btnLlamar, gbc);
        
        // Botón finalizar llamada
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JButton btnFinalizar = crearBoton("❌ Finalizar Llamada", new Color(140, 60, 60));
        btnFinalizar.addActionListener(e -> {
            try {
                controller.finalizarLlamada();
                vista.mostrarMensaje("Llamada finalizada");
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnFinalizar, gbc);
        
        // Sección Clase A
        gbc.gridx = 0;
        gbc.gridy = 6;
        JLabel lblClaseA = new JLabel("━━━ Función Clase A ━━━");
        lblClaseA.setFont(new Font("Arial", Font.BOLD, 14));
        lblClaseA.setForeground(new Color(255, 215, 0));
        lblClaseA.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblClaseA, gbc);
        
        // Botón cambiar salida de audio
        gbc.gridy = 7;
        JButton btnCambiarAudio = crearBoton("🔊 Cambiar Audio (Speaker/Auriculares)", new Color(100, 80, 140));
        btnCambiarAudio.addActionListener(e -> {
            try {
                controller.cambiarAudioSalida();
                vista.actualizarDisplay();
            } catch (IllegalStateException ex) {
                vista.mostrarError(ex.getMessage());
            }
        });
        add(btnCambiarAudio, gbc);
    }
    
    /**
     * Muestra la lista de contactos
     */
    private void mostrarContactos() {
        ArrayList<Contacto> contactos = controller.getContactos();
        
        if (contactos.isEmpty()) {
            vista.mostrarMensaje("No hay contactos disponibles");
            return;
        }
        
        StringBuilder lista = new StringBuilder("CONTACTOS:\n\n");
        for (int i = 0; i < contactos.size(); i++) {
            lista.append(String.format("%d. %s\n", i + 1, contactos.get(i)));
        }
        
        JTextArea textArea = new JTextArea(lista.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setBackground(new Color(240, 240, 240));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(350, 250));
        
        JOptionPane.showMessageDialog(this, scrollPane, 
            "Lista de Contactos", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Realiza una llamada a un contacto
     */
    private void llamarContacto() {
        try {
            if (!controller.isTelefonoConectado()) {
                vista.mostrarError("Debe conectar un teléfono primero");
                return;
            }
            
            ArrayList<Contacto> contactos = controller.getContactos();
            
            if (contactos.isEmpty()) {
                vista.mostrarError("No hay contactos disponibles");
                return;
            }
            
            String[] nombresContactos = new String[contactos.size()];
            for (int i = 0; i < contactos.size(); i++) {
                nombresContactos[i] = (i + 1) + ". " + contactos.get(i).toString();
            }
            
            String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione un contacto para llamar:",
                "Llamar Contacto",
                JOptionPane.QUESTION_MESSAGE,
                null,
                nombresContactos,
                nombresContactos[0]
            );
            
            if (seleccion != null) {
                int indice = Integer.parseInt(seleccion.substring(0, 1)) - 1;
                controller.llamarContacto(indice);
                vista.mostrarMensaje("Llamando a " + contactos.get(indice).getNombre());
                vista.actualizarDisplay();
            }
        } catch (IllegalStateException | IllegalArgumentException ex) {
            vista.mostrarError(ex.getMessage());
        }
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
