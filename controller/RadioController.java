package controller;


import model.*;
import java.util.ArrayList;

/**
 * Controlador del sistema de radio.
 * Implementa el patrón MVC como intermediario entre el modelo y la vista.
 * 
 * @author Carlos Altan
 * @version 1.0
 */
public class RadioController {
    
    private IRadioClaseA radio;
    
    /**
     * Constructor que recibe la instancia del radio
     * @param radio Instancia que implementa IRadioClaseA
     */
    public RadioController(IRadioClaseA radio) {
        this.radio = radio;
    }
    
    // ==================== Métodos Generales ====================
    
    /**
     * Enciende el radio
     */
    public void encender() {
        radio.encender();
    }
    
    /**
     * Apaga el radio
     */
    public void apagar() {
        radio.apagar();
    }
    
    /**
     * Sube el volumen
     */
    public void subirVolumen() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.subirVolumen();
    }
    
    /**
     * Baja el volumen
     */
    public void bajarVolumen() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.bajarVolumen();
    }
    
    /**
     * Cambia el modo de operación
     * @param modo Modo a activar
     */
    public void cambiarModo(String modo) {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.cambiarModo(modo);
    }
    
    /**
     * Obtiene el estado completo del radio
     * @return String con el estado formateado
     */
    public String getEstado() {
        return radio.getEstado();
    }
    
    // ==================== Métodos Modo Radio ====================
    
    /**
     * Cambia entre FM y AM
     */
    public void cambiarBanda() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.cambiarBanda();
    }
    
    /**
     * Sube la frecuencia
     */
    public void subirFrecuencia() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.cambiarFrecuencia(0.5);
    }
    
    /**
     * Baja la frecuencia
     */
    public void bajarFrecuencia() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.cambiarFrecuencia(-0.5);
    }
    
    /**
     * Guarda la emisora actual
     * @param posicion Posición donde guardar (1-50)
     */
    public void guardarEmisora(int posicion) {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        if (posicion < 1 || posicion > 50) {
            throw new IllegalArgumentException("La posición debe estar entre 1 y 50");
        }
        radio.guardarEmisora(posicion);
    }
    
    /**
     * Carga una emisora guardada
     * @param posicion Posición a cargar (1-50)
     */
    public void cargarEmisora(int posicion) {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        if (posicion < 1 || posicion > 50) {
            throw new IllegalArgumentException("La posición debe estar entre 1 y 50");
        }
        Emisora[] emisoras = radio.getEmisorasGuardadas();
        if (emisoras[posicion - 1] == null) {
            throw new IllegalStateException("No hay emisora guardada en la posición " + posicion);
        }
        radio.cargarEmisora(posicion);
    }
    
    /**
     * Obtiene las emisoras guardadas
     * @return Arreglo de emisoras
     */
    public Emisora[] getEmisorasGuardadas() {
        return radio.getEmisorasGuardadas();
    }
    
    // ==================== Métodos Modo Reproducción ====================
    
    /**
     * Selecciona una lista de reproducción
     * @param indice Índice de la lista
     */
    public void seleccionarLista(int indice) {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        ArrayList<ListaReproduccion> listas = radio.getListasReproduccion();
        if (indice < 0 || indice >= listas.size()) {
            throw new IllegalArgumentException("Índice de lista inválido");
        }
        radio.seleccionarLista(indice);
    }
    
    /**
     * Avanza a la siguiente canción
     */
    public void siguienteCancion() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.siguienteCancion();
    }
    
    /**
     * Retrocede a la canción anterior
     */
    public void cancionAnterior() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.cancionAnterior();
    }
    
    /**
     * Obtiene las listas de reproducción
     * @return Lista de listas
     */
    public ArrayList<ListaReproduccion> getListasReproduccion() {
        return radio.getListasReproduccion();
    }
    
    // ==================== Métodos Modo Teléfono ====================
    
    /**
     * Conecta el teléfono
     */
    public void conectarTelefono() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.conectarTelefono();
    }
    
    /**
     * Desconecta el teléfono
     */
    public void desconectarTelefono() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.desconectarTelefono();
    }
    
    /**
     * Llama a un contacto
     * @param indice Índice del contacto
     */
    public void llamarContacto(int indice) {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        if (!radio.isTelefonoConectado()) {
            throw new IllegalStateException("Debe conectar un teléfono primero");
        }
        ArrayList<Contacto> contactos = radio.getContactos();
        if (indice < 0 || indice >= contactos.size()) {
            throw new IllegalArgumentException("Índice de contacto inválido");
        }
        radio.llamarContacto(indice);
    }
    
    /**
     * Finaliza la llamada actual
     */
    public void finalizarLlamada() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        if (!radio.isEnLlamada()) {
            throw new IllegalStateException("No hay llamada en curso");
        }
        radio.finalizarLlamada();
    }
    
    /**
     * Cambia la salida de audio (Clase A)
     */
    public void cambiarAudioSalida() {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        radio.cambiarAudioSalida();
    }
    
    /**
     * Obtiene los contactos
     * @return Lista de contactos
     */
    public ArrayList<Contacto> getContactos() {
        return radio.getContactos();
    }
    
    /**
     * Verifica si el teléfono está conectado
     * @return true si está conectado
     */
    public boolean isTelefonoConectado() {
        return radio.isTelefonoConectado();
    }
    
    /**
     * Verifica si hay una llamada activa
     * @return true si hay llamada
     */
    public boolean isEnLlamada() {
        return radio.isEnLlamada();
    }
    
    // ==================== Métodos Modo Productividad ====================
    
    /**
     * Planifica un viaje
     * @param destino Destino del viaje
     * @param fecha Fecha del viaje
     * @param hora Hora del viaje
     */
    public void planificarViaje(String destino, String fecha, String hora) {
        if (!radio.isEncendido()) {
            throw new IllegalStateException("El radio está apagado");
        }
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("El destino no puede estar vacío");
        }
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía");
        }
        if (hora == null || hora.trim().isEmpty()) {
            throw new IllegalArgumentException("La hora no puede estar vacía");
        }
        radio.planificarViaje(destino, fecha, hora);
    }
    
    /**
     * Obtiene los viajes planificados
     * @return Lista de viajes
     */
    public ArrayList<Viaje> getViajes() {
        return radio.getViajes();
    }
    
    // ==================== Getters ====================
    
    /**
     * Verifica si el radio está encendido
     * @return true si está encendido
     */
    public boolean isEncendido() {
        return radio.isEncendido();
    }
    
    /**
     * Obtiene el volumen actual
     * @return Volumen (0-100)
     */
    public int getVolumen() {
        return radio.getVolumen();
    }
    
    /**
     * Obtiene el modo actual
     * @return Modo activo
     */
    public String getModoActual() {
        return radio.getModoActual();
    }
}