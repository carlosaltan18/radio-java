package model;

/**
 * Representa un contacto telefónico
 * @author Carlos Altan
 * @version 1.0
 */
public class Contacto {
    private String nombre;
    private String telefono;
    
    /**
     * Constructor
     * @param nombre Nombre del contacto
     * @param telefono Número telefónico
     */
    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }
    
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    
    @Override
    public String toString() {
        return nombre + " - " + telefono;
    }
}
