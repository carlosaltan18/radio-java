package model;

/**
 * Representa una canción con sus metadatos
 * @author Carlos Altan
 * @version 1.0
 */
public class Cancion {
    private String nombre;
    private String autor;
    private String duracion;
    private String genero;
    
    /**
     * Constructor
     * @param nombre Nombre de la canción
     * @param autor Autor/artista
     * @param duracion Duración en formato mm:ss
     * @param genero Género musical
     */
    public Cancion(String nombre, String autor, String duracion, String genero) {
        this.nombre = nombre;
        this.autor = autor;
        this.duracion = duracion;
        this.genero = genero;
    }
    
    public String getNombre() { return nombre; }
    public String getAutor() { return autor; }
    public String getDuracion() { return duracion; }
    public String getGenero() { return genero; }
    
    @Override
    public String toString() {
        return nombre + " - " + autor;
    }
}