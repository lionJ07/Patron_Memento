package Patron_Memento;
import Patron_Memento.Memento;
import java.util.HashMap;
import java.util.Map;

public class CareTaker {
    private final Map<String, Memento> buildsGuardadas = new HashMap<>();

    public void guardarBuild(String nombreBuild, Memento memento) {
        buildsGuardadas.put(nombreBuild, new Memento(
                memento.getNombre(),
                memento.getClase(),
                memento.getNivel(),
                memento.getPuntosVida(),
                memento.getPuntosMana(),
                memento.getEstadisticas(),
                nombreBuild
        ));
        System.out.println("Build '" + nombreBuild + "' guardada correctamente.");
    }

    public Memento obtenerBuild(String nombreBuild) {
        Memento m = buildsGuardadas.get(nombreBuild);
        if (m == null) {
            System.out.println("No existe la build '" + nombreBuild + "'");
        }
        return m;
    }

    public void listarBuilds() {
        System.out.println("Builds guardadas");
        for (String nombre : buildsGuardadas.keySet()) {
            System.out.println("- " + nombre);
        }
    }
}