package model;

/**
 * Representa un viaje planificado
 * @author Carlos Altan
 * @version 1.0
 */
public class Viaje {
    private String destino;
    private String fecha;
    private String hora;
    
    /**
     * Constructor
     * @param destino Destino del viaje
     * @param fecha Fecha del viaje
     * @param hora Hora del viaje
     */
    public Viaje(String destino, String fecha, String hora) {
        this.destino = destino;
        this.fecha = fecha;
        this.hora = hora;
    }
    
    public String getDestino() { return destino; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    
    @Override
    public String toString() {
        return destino + " - " + fecha + " a las " + hora;
    }
}