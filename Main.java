package Patron_Memento;
import Patron_Memento.CareTaker;
import Patron_Memento.PersonajeJuego;
public class Main {
    public static void main(String[] args) {
        PersonajeJuego pj = new PersonajeJuego("Dovahkin", "Guerrero");
        CareTaker caretaker = new CareTaker();

        System.out.println(pj);

        caretaker.guardarBuild("Build Base", pj.guardarEstado());

        pj.cambiarClase("Mago");
        pj.distribuirPuntos("inteligencia", 15);
        pj.subirNivel();
        pj.aplicarCambios();

        System.out.println("\nDespués de aplicar cambios:");
        System.out.println(pj);

        caretaker.guardarBuild("Build Mago", pj.guardarEstado());

        pj.restaurarEstado(caretaker.obtenerBuild("Build Base"));
        System.out.println("\nDespués de restaurar:");
        System.out.println(pj);

        caretaker.listarBuilds();
    }
}