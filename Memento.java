package Patron_Memento;
import java.util.Map;

public class Memento {
    private final String nombre;
    private final String clase;
    private final int nivel;
    private final int puntosVida;
    private final int puntosMana;
    private final Map<String, Integer> estadisticas;
    private final String nombreBuild;

    public Memento(String nombre, String clase, int nivel, int puntosVida, int puntosMana,
                   Map<String, Integer> estadisticas) {
        this(nombre, clase, nivel, puntosVida, puntosMana, estadisticas, "SinNombre");
    }

    public Memento(String nombre, String clase, int nivel, int puntosVida, int puntosMana,
                   Map<String, Integer> estadisticas, String nombreBuild) {
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = nivel;
        this.puntosVida = puntosVida;
        this.puntosMana = puntosMana;
        this.estadisticas = estadisticas;
        this.nombreBuild = nombreBuild;
    }

    public String getNombre() { return nombre; }
    public String getClase() { return clase; }
    public int getNivel() { return nivel; }
    public int getPuntosVida() { return puntosVida; }
    public int getPuntosMana() { return puntosMana; }
    public Map<String, Integer> getEstadisticas() { return estadisticas; }
    public String getNombreBuild() { return nombreBuild; }
}
