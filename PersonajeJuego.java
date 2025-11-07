package Patron_Memento;
import java.util.HashMap;
import java.util.Map;

public class PersonajeJuego {
    private String nombre;
    private String clase;
    private int nivel;
    private int puntosVida;
    private int puntosMana;
    private Map<String, Integer> estadisticas;
    private Map<String, Integer> cambiosTemporales;

    public PersonajeJuego(String nombre, String clase) {
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = 1;
        this.puntosVida = 100;
        this.puntosMana = 50;

        this.estadisticas = new HashMap<>();
        estadisticas.put("fuerza", 10);
        estadisticas.put("inteligencia", 10);
        estadisticas.put("agilidad", 10);

        this.cambiosTemporales = new HashMap<>(estadisticas);
    }

    public void cambiarClase(String nuevaClase) {
        if (nuevaClase.equalsIgnoreCase("Guerrero") ||
            nuevaClase.equalsIgnoreCase("Mago") ||
            nuevaClase.equalsIgnoreCase("Arquero")) {
            this.clase = nuevaClase;
        } else {
            System.out.println("Clase no válida. Usa Guerrero, Mago o Arquero.");
        }
    }

    public void subirNivel() {
        nivel++;
        puntosVida += 20;
        puntosMana += 10;
        System.out.println(nombre + " ha subido a nivel: " + nivel + " :D");
    }

    public void distribuirPuntos(String estadistica, int cantidad) {
        if (!estadisticas.containsKey(estadistica)) {
            System.out.println("Estadística no válida.");
            return;
        }
        int actual = cambiosTemporales.getOrDefault(estadistica, 0);
        int nuevoValor = actual + cantidad;

        if (nuevoValor < 0) {
            System.out.println("No se pueden tener estadísticas negativas.");
            return;
        }

        cambiosTemporales.put(estadistica, nuevoValor);
    }

    public void equiparItem(String item) {
        System.out.println(nombre + " ha equipado: " + item);
    }

    public void aplicarCambios() {
        estadisticas.putAll(cambiosTemporales);
        System.out.println("Cambios aplicados con éxito.");
    }

    public void cancelarCambios() {
        cambiosTemporales = new HashMap<>(estadisticas);
        System.out.println("Cambios cancelados, restaurando valores anteriores.");
    }

    public Memento guardarEstado() {
        return new Memento(nombre, clase, nivel, puntosVida, puntosMana, new HashMap<>(estadisticas));
    }

    public void restaurarEstado(Memento memento) {
        this.nombre = memento.getNombre();
        this.clase = memento.getClase();
        this.nivel = memento.getNivel();
        this.puntosVida = memento.getPuntosVida();
        this.puntosMana = memento.getPuntosMana();
        this.estadisticas = new HashMap<>(memento.getEstadisticas());
        this.cambiosTemporales = new HashMap<>(memento.getEstadisticas());
        System.out.println("Estado restaurado a build: " + memento.getNombreBuild());
    }

    @Override
    public String toString() {
        return "PersonajeJuego {" +
                "nombre='" + nombre + '\'' +
                ", clase='" + clase + '\'' +
                ", nivel=" + nivel +
                ", vida=" + puntosVida +
                ", mana=" + puntosMana +
                ", estadisticas=" + estadisticas +
                '}';
    }
}
