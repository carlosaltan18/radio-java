package model;


/**
 * Representa una emisora de radio guardada
 * @author Carlos Altan
 * @version 1.0
 */
public class Emisora {
    private double frecuencia;
    private boolean esFM;
    private String nombre;
    
    /**
     * Constructor
     * @param frecuencia Frecuencia de la emisora
     * @param esFM true si es FM, false si es AM
     * @param nombre Nombre de la emisora
     */
    public Emisora(double frecuencia, boolean esFM, String nombre) {
        this.frecuencia = frecuencia;
        this.esFM = esFM;
        this.nombre = nombre;
    }
    
    public double getFrecuencia() { return frecuencia; }
    public boolean isEsFM() { return esFM; }
    public String getNombre() { return nombre; }
    
    @Override
    public String toString() {
        return nombre + " - " + String.format("%.1f", frecuencia) + (esFM ? " MHz" : " KHz");
    }
}
