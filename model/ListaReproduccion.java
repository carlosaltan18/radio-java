package model;
import java.util.ArrayList;

/**
 * Representa una lista de reproducción con múltiples canciones
 * @author Carlos Altan
 * @version 1.0
 */
public class ListaReproduccion {
    private String nombre;
    private ArrayList<Cancion> canciones;
    
    /**
     * Constructor
     * @param nombre Nombre de la lista
     */
    public ListaReproduccion(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<>();
    }
    
    /**
     * Agrega una canción a la lista
     * @param cancion Canción a agregar
     */
    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }
    
    public ArrayList<Cancion> getCanciones() { return canciones; }
    public String getNombre() { return nombre; }
    
    /**
     * Obtiene una canción específica
     * @param indice Índice de la canción
     * @return Canción en esa posición
     */
    public Cancion getCancion(int indice) {
        if (indice >= 0 && indice < canciones.size()) {
            return canciones.get(indice);
        }
        return null;
    }
    
    /**
     * Obtiene el tamaño de la lista
     * @return Número de canciones
     */
    public int getTamanio() {
        return canciones.size();
    }
    
    @Override
    public String toString() {
        return nombre + " (" + canciones.size() + " canciones)";
    }
}
