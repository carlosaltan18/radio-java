package model;

/**
 * Interface para radios de vehículos Mercedes-Benz Clase A.
 * Define todas las funcionalidades disponibles para esta clase de vehículo.
 * 
 * @author Carlos Altan
 * @version 1.0
 */
public interface IRadioClaseA {
    
    /**
     * Enciende el radio
     */
    void encender();
    
    /**
     * Apaga el radio
     */
    void apagar();
    
    /**
     * Sube el volumen en 1 unidad
     */
    void subirVolumen();
    
    /**
     * Baja el volumen en 1 unidad
     */
    void bajarVolumen();
    
    /**
     * Cambia el modo de operación del radio
     * @param modo Modo a activar (RADIO, REPRODUCCION, TELEFONO, PRODUCTIVIDAD)
     */
    void cambiarModo(String modo);
    
    /**
     * Cambia entre banda FM y AM
     */
    void cambiarBanda();
    
    /**
     * Cambia la frecuencia actual
     * @param incremento Valor a sumar/restar a la frecuencia (0.5, -0.5, etc.)
     */
    void cambiarFrecuencia(double incremento);
    
    /**
     * Guarda la emisora actual en una posición
     * @param posicion Posición donde guardar (1-50)
     */
    void guardarEmisora(int posicion);
    
    /**
     * Carga una emisora guardada
     * @param posicion Posición de la emisora a cargar (1-50)
     */
    void cargarEmisora(int posicion);
    
    /**
     * Selecciona una lista de reproducción
     * @param indice Índice de la lista a seleccionar
     */
    void seleccionarLista(int indice);
    
    /**
     * Avanza a la siguiente canción
     */
    void siguienteCancion();
    
    /**
     * Retrocede a la canción anterior
     */
    void cancionAnterior();
    
    /**
     * Conecta un teléfono al sistema
     */
    void conectarTelefono();
    
    /**
     * Desconecta el teléfono del sistema
     */
    void desconectarTelefono();
    
    /**
     * Realiza una llamada a un contacto
     * @param indice Índice del contacto en la lista
     */
    void llamarContacto(int indice);
    
    /**
     * Finaliza la llamada actual
     */
    void finalizarLlamada();
    
    /**
     * Cambia entre speaker y auriculares (Clase A)
     */
    void cambiarAudioSalida();
    
    /**
     * Planifica un nuevo viaje (Clase A)
     * @param destino Destino del viaje
     * @param fecha Fecha del viaje
     * @param hora Hora del viaje
     */
    void planificarViaje(String destino, String fecha, String hora);
    
    /**
     * Obtiene el estado actual completo del radio
     * @return String con toda la información del estado
     */
    String getEstado();
    
    /**
     * Verifica si el radio está encendido
     * @return true si está encendido, false si no
     */
    boolean isEncendido();
    
    /**
     * Obtiene el volumen actual
     * @return Valor del volumen (0-100)
     */
    int getVolumen();
    
    /**
     * Obtiene el modo actual
     * @return Modo activo del radio
     */
    String getModoActual();
    
    /**
     * Obtiene la lista de emisoras guardadas
     * @return Arreglo de emisoras
     */
    model.Emisora[] getEmisorasGuardadas();
    
    /**
     * Obtiene las listas de reproducción disponibles
     * @return Lista de listas de reproducción
     */
    java.util.ArrayList<model.ListaReproduccion> getListasReproduccion();
    
    /**
     * Obtiene la lista de contactos
     * @return Lista de contactos
     */
    java.util.ArrayList<model.Contacto> getContactos();
    
    /**
     * Obtiene la lista de viajes planificados
     * @return Lista de viajes
     */
    java.util.ArrayList<model.Viaje> getViajes();
    
    /**
     * Obtiene la frecuencia actual
     * @return Frecuencia actual
     */
    double getFrecuenciaActual();
    
    /**
     * Verifica si está en banda FM
     * @return true si es FM, false si es AM
     */
    boolean isBandaFM();
    
    /**
     * Obtiene el índice de la lista de reproducción actual
     * @return Índice de la lista actual
     */
    int getListaActual();
    
    /**
     * Obtiene el índice de la canción actual
     * @return Índice de la canción actual
     */
    int getCancionActual();
    
    /**
     * Verifica si hay un teléfono conectado
     * @return true si está conectado, false si no
     */
    boolean isTelefonoConectado();
    
    /**
     * Verifica si hay una llamada en curso
     * @return true si hay llamada activa, false si no
     */
    boolean isEnLlamada();
    
    /**
     * Obtiene el contacto con el que se está hablando
     * @return Índice del contacto o -1 si no hay llamada
     */
    int getContactoLlamada();
    
    /**
     * Obtiene el tipo de salida de audio actual
     * @return "Speaker" o "Auriculares"
     */
    String getSalidaAudio();
}