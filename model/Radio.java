package model;

import java.util.ArrayList;

/**
 * Clase que implementa el sistema de radio para vehículos Mercedes-Benz Clase A.
 * Maneja todos los modos: Radio, Reproducción, Teléfono y Productividad.
 * 
 * @author Carlos Altan
 * @version 1.0
 */
public class Radio implements IRadioClaseA {
    
    // Atributos generales
    private boolean encendido;
    private int volumen;
    private String modoActual;
    
    // Atributos modo radio
    private boolean bandaFM;
    private double frecuenciaActual;
    private Emisora[] emisorasGuardadas;
    private int numEmisoras;
    
    // Atributos modo reproducción
    private ArrayList<ListaReproduccion> listas;
    private int listaActual;
    private int cancionActual;
    
    // Atributos modo teléfono
    private boolean telefonoConectado;
    private ArrayList<Contacto> contactos;
    private boolean enLlamada;
    private int contactoLlamada;
    private String salidaAudio; // "Speaker" o "Auriculares"
    
    // Atributos modo productividad
    private ArrayList<Viaje> viajes;
    
    /**
     * Constructor que inicializa el radio con valores por defecto
     */
    public Radio() {
        this.encendido = false;
        this.volumen = 50;
        this.modoActual = "RADIO";
        
        // Inicializar modo radio
        this.bandaFM = true;
        this.frecuenciaActual = 95.0;
        this.emisorasGuardadas = new Emisora[50];
        this.numEmisoras = 0;
        
        // Inicializar modo reproducción
        this.listas = new ArrayList<>();
        inicializarListasReproduccion();
        this.listaActual = 0;
        this.cancionActual = 0;
        
        // Inicializar modo teléfono
        this.telefonoConectado = false;
        this.contactos = new ArrayList<>();
        inicializarContactos();
        this.enLlamada = false;
        this.contactoLlamada = -1;
        this.salidaAudio = "Speaker";
        
        // Inicializar modo productividad
        this.viajes = new ArrayList<>();
    }
    
    /**
     * Inicializa listas de reproducción de prueba
     */
    private void inicializarListasReproduccion() {
        ListaReproduccion lista1 = new ListaReproduccion("Rock Clásico");
        lista1.agregarCancion(new Cancion("Bohemian Rhapsody", "Queen", "5:55", "Rock"));
        lista1.agregarCancion(new Cancion("Stairway to Heaven", "Led Zeppelin", "8:02", "Rock"));
        lista1.agregarCancion(new Cancion("Hotel California", "Eagles", "6:30", "Rock"));
        listas.add(lista1);
        
        ListaReproduccion lista2 = new ListaReproduccion("Pop Moderno");
        lista2.agregarCancion(new Cancion("Blinding Lights", "The Weeknd", "3:20", "Pop"));
        lista2.agregarCancion(new Cancion("Levitating", "Dua Lipa", "3:23", "Pop"));
        lista2.agregarCancion(new Cancion("Shape of You", "Ed Sheeran", "3:53", "Pop"));
        listas.add(lista2);
        
        ListaReproduccion lista3 = new ListaReproduccion("Jazz Suave");
        lista3.agregarCancion(new Cancion("Take Five", "Dave Brubeck", "5:24", "Jazz"));
        lista3.agregarCancion(new Cancion("So What", "Miles Davis", "9:22", "Jazz"));
        lista3.agregarCancion(new Cancion("Blue in Green", "Bill Evans", "5:37", "Jazz"));
        listas.add(lista3);
    }
    
    /**
     * Inicializa contactos de prueba
     */
    private void inicializarContactos() {
        contactos.add(new Contacto("Juan Pérez", "1234-5678"));
        contactos.add(new Contacto("María García", "2345-6789"));
        contactos.add(new Contacto("Carlos López", "3456-7890"));
        contactos.add(new Contacto("Ana Martínez", "4567-8901"));
        contactos.add(new Contacto("Servicio Mercedes", "5678-9012"));
    }
    
    @Override
    public void encender() {
        this.encendido = true;
    }
    
    @Override
    public void apagar() {
        this.encendido = false;
        if (enLlamada) {
            finalizarLlamada();
        }
    }
    
    @Override
    public void subirVolumen() {
        if (!encendido) return;
        if (volumen < 100) {
            volumen++;
        }
    }
    
    @Override
    public void bajarVolumen() {
        if (!encendido) return;
        if (volumen > 0) {
            volumen--;
        }
    }
    
    @Override
    public void cambiarModo(String modo) {
        if (!encendido) return;
        String modoUpper = modo.toUpperCase();
        if (modoUpper.equals("RADIO") || modoUpper.equals("REPRODUCCION") || 
            modoUpper.equals("TELEFONO") || modoUpper.equals("PRODUCTIVIDAD")) {
            this.modoActual = modoUpper;
        }
    }
    
    @Override
    public void cambiarBanda() {
        if (!encendido) return;
        bandaFM = !bandaFM;
        if (bandaFM) {
            frecuenciaActual = 95.0;
        } else {
            frecuenciaActual = 1070.0;
        }
    }
    
    @Override
    public void cambiarFrecuencia(double incremento) {
        if (!encendido) return;
        double nuevaFrecuencia = frecuenciaActual + incremento;
        
        if (bandaFM) {
            if (nuevaFrecuencia >= 87.5 && nuevaFrecuencia <= 108.0) {
                frecuenciaActual = nuevaFrecuencia;
            } else if (nuevaFrecuencia < 87.5) {
                frecuenciaActual = 108.0;
            } else {
                frecuenciaActual = 87.5;
            }
        } else {
            if (nuevaFrecuencia >= 530 && nuevaFrecuencia <= 1610) {
                frecuenciaActual = nuevaFrecuencia;
            } else if (nuevaFrecuencia < 530) {
                frecuenciaActual = 1610;
            } else {
                frecuenciaActual = 530;
            }
        }
    }
    
    @Override
    public void guardarEmisora(int posicion) {
        if (!encendido) return;
        if (posicion >= 1 && posicion <= 50) {
            String nombre = (bandaFM ? "FM " : "AM ") + frecuenciaActual;
            emisorasGuardadas[posicion - 1] = new Emisora(frecuenciaActual, bandaFM, nombre);
            if (posicion > numEmisoras) {
                numEmisoras = posicion;
            }
        }
    }
    
    @Override
    public void cargarEmisora(int posicion) {
        if (!encendido) return;
        if (posicion >= 1 && posicion <= 50 && emisorasGuardadas[posicion - 1] != null) {
            Emisora emisora = emisorasGuardadas[posicion - 1];
            this.frecuenciaActual = emisora.getFrecuencia();
            this.bandaFM = emisora.isEsFM();
        }
    }
    
    @Override
    public void seleccionarLista(int indice) {
        if (!encendido) return;
        if (indice >= 0 && indice < listas.size()) {
            listaActual = indice;
            cancionActual = 0;
        }
    }
    
    @Override
    public void siguienteCancion() {
        if (!encendido) return;
        if (listas.isEmpty()) return;
        
        ListaReproduccion lista = listas.get(listaActual);
        if (cancionActual < lista.getTamanio() - 1) {
            cancionActual++;
        } else {
            cancionActual = 0;
        }
    }
    
    @Override
    public void cancionAnterior() {
        if (!encendido) return;
        if (listas.isEmpty()) return;
        
        ListaReproduccion lista = listas.get(listaActual);
        if (cancionActual > 0) {
            cancionActual--;
        } else {
            cancionActual = lista.getTamanio() - 1;
        }
    }
    
    @Override
    public void conectarTelefono() {
        if (!encendido) return;
        telefonoConectado = true;
    }
    
    @Override
    public void desconectarTelefono() {
        if (!encendido) return;
        if (enLlamada) {
            finalizarLlamada();
        }
        telefonoConectado = false;
    }
    
    @Override
    public void llamarContacto(int indice) {
        if (!encendido || !telefonoConectado) return;
        if (indice >= 0 && indice < contactos.size()) {
            enLlamada = true;
            contactoLlamada = indice;
        }
    }
    
    @Override
    public void finalizarLlamada() {
        if (!encendido) return;
        enLlamada = false;
        contactoLlamada = -1;
    }
    
    @Override
    public void cambiarAudioSalida() {
        if (!encendido) return;
        if (salidaAudio.equals("Speaker")) {
            salidaAudio = "Auriculares";
        } else {
            salidaAudio = "Speaker";
        }
    }
    
    @Override
    public void planificarViaje(String destino, String fecha, String hora) {
        if (!encendido) return;
        viajes.add(new Viaje(destino, fecha, hora));
    }
    
    @Override
    public String getEstado() {
        StringBuilder estado = new StringBuilder();
        estado.append("════════════════════════════════════════\n");
        estado.append("     MERCEDES-BENZ CLASE A - RADIO\n");
        estado.append("════════════════════════════════════════\n\n");
        
        if (!encendido) {
            estado.append("Estado: APAGADO\n");
            estado.append("\nPresione ENCENDER para activar el sistema");
            return estado.toString();
        }
        
        estado.append("Estado: ENCENDIDO | Volumen: ").append(volumen).append("\n");
        estado.append("Modo: ").append(modoActual).append("\n");
        estado.append("────────────────────────────────────────\n\n");
        
        switch (modoActual) {
            case "RADIO":
                estado.append("🔘 MODO RADIO\n\n");
                estado.append("Banda: ").append(bandaFM ? "FM" : "AM").append("\n");
                estado.append("Frecuencia: ").append(String.format("%.1f", frecuenciaActual));
                estado.append(bandaFM ? " MHz\n" : " KHz\n");
                
                int posicionGuardada = buscarEmisora();
                if (posicionGuardada != -1) {
                    estado.append("Emisora guardada en posición: ").append(posicionGuardada + 1).append("\n");
                }
                break;
                
            case "REPRODUCCION":
                estado.append("🎵 MODO REPRODUCCIÓN\n\n");
                if (!listas.isEmpty()) {
                    ListaReproduccion lista = listas.get(listaActual);
                    estado.append("Lista: ").append(lista.getNombre()).append("\n");
                    Cancion cancion = lista.getCancion(cancionActual);
                    estado.append("\nCanción actual:\n");
                    estado.append("  Nombre: ").append(cancion.getNombre()).append("\n");
                    estado.append("  Autor: ").append(cancion.getAutor()).append("\n");
                    estado.append("  Duración: ").append(cancion.getDuracion()).append("\n");
                    estado.append("  Género: ").append(cancion.getGenero()).append("\n");
                    estado.append("\nCanción ").append(cancionActual + 1).append(" de ").append(lista.getTamanio());
                }
                break;
                
            case "TELEFONO":
                estado.append("📞 MODO TELÉFONO\n\n");
                if (!telefonoConectado) {
                    estado.append("Estado: Teléfono no conectado\n");
                    estado.append("Conecte un teléfono para usar esta función");
                } else {
                    estado.append("Estado: Teléfono conectado\n");
                    if (enLlamada) {
                        Contacto contacto = contactos.get(contactoLlamada);
                        estado.append("\n🔊 LLAMADA EN CURSO\n");
                        estado.append("Contacto: ").append(contacto.getNombre()).append("\n");
                        estado.append("Número: ").append(contacto.getTelefono()).append("\n");
                        estado.append("Salida de audio: ").append(salidaAudio).append("\n");
                    } else {
                        estado.append("Sin llamada activa\n");
                        estado.append("Contactos disponibles: ").append(contactos.size());
                    }
                }
                break;
                
            case "PRODUCTIVIDAD":
                estado.append("📋 MODO PRODUCTIVIDAD\n\n");
                estado.append("Función: Planificar Viajes\n");
                estado.append("Viajes guardados: ").append(viajes.size()).append("\n");
                if (!viajes.isEmpty()) {
                    estado.append("\nPróximo viaje:\n");
                    Viaje viaje = viajes.get(viajes.size() - 1);
                    estado.append("  Destino: ").append(viaje.getDestino()).append("\n");
                    estado.append("  Fecha: ").append(viaje.getFecha()).append("\n");
                    estado.append("  Hora: ").append(viaje.getHora());
                }
                break;
        }
        
        return estado.toString();
    }
    
    /**
     * Busca si la frecuencia actual está guardada
     * @return posición de la emisora o -1 si no está guardada
     */
    private int buscarEmisora() {
        for (int i = 0; i < 50; i++) {
            if (emisorasGuardadas[i] != null && 
                Math.abs(emisorasGuardadas[i].getFrecuencia() - frecuenciaActual) < 0.01 &&
                emisorasGuardadas[i].isEsFM() == bandaFM) {
                return i;
            }
        }
        return -1;
    }
    
    // Getters
    @Override
    public boolean isEncendido() { return encendido; }
    
    @Override
    public int getVolumen() { return volumen; }
    
    @Override
    public String getModoActual() { return modoActual; }
    
    @Override
    public Emisora[] getEmisorasGuardadas() { return emisorasGuardadas; }
    
    @Override
    public ArrayList<ListaReproduccion> getListasReproduccion() { return listas; }
    
    @Override
    public ArrayList<Contacto> getContactos() { return contactos; }
    
    @Override
    public ArrayList<Viaje> getViajes() { return viajes; }
    
    @Override
    public double getFrecuenciaActual() { return frecuenciaActual; }
    
    @Override
    public boolean isBandaFM() { return bandaFM; }
    
    @Override
    public int getListaActual() { return listaActual; }
    
    @Override
    public int getCancionActual() { return cancionActual; }
    
    @Override
    public boolean isTelefonoConectado() { return telefonoConectado; }
    
    @Override
    public boolean isEnLlamada() { return enLlamada; }
    
    @Override
    public int getContactoLlamada() { return contactoLlamada; }
    
    @Override
    public String getSalidaAudio() { return salidaAudio; }
}