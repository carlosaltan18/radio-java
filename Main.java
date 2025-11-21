import controller.RadioController;
import model.Radio;
import view.RadioView;
import javax.swing.SwingUtilities;

/**
 * Clase principal que inicia el sistema de radio Mercedes-Benz
 * @author Carlos Altan
 * @version 1.0
 */
public class Main {
    
    /**
     * Método principal que inicia la aplicación
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Crear instancia del modelo (Radio Clase A)
            Radio radio = new Radio();
            
            // Crear controlador con el modelo
            RadioController controller = new RadioController(radio);
            
            // Crear y mostrar la vista
            RadioView vista = new RadioView(controller);
            vista.setVisible(true);
        });
    }
}
