import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        Personaje guerrero1 = new Guerrero ( "Espartano", 10,120);
        Personaje guerrero2 = new Guerrero ("Esbirro", 30, 200);
        Personaje mago1 = new Mago("mago fuego", 11, 80);
        Personaje mago2 = new Mago("mago electrico", 14, 100);
        Paladin paladin1 = new Paladin("aurelio", 8, 300);
        Paladin paladin2 = new Paladin("jose mota", 15, 150);

        List<Personaje> grupoJugador = new ArrayList<>();
        grupoJugador.add(guerrero1);
        grupoJugador.add(guerrero2);
        grupoJugador.add(mago1);
        grupoJugador.add(mago2);
        grupoJugador.add(paladin1);
        grupoJugador.add(paladin2);

        for (Personaje personaje : grupoJugador) {
            personaje.realizarAccion();
        }

        List<LanzadorHechizos> lanzadores = new ArrayList<>();
        lanzadores.add((LanzadorHechizos) mago1);
        lanzadores.add((LanzadorHechizos) mago2);
        lanzadores.add(paladin1);
        lanzadores.add(paladin2);


        for (LanzadorHechizos lanzador : lanzadores) {
            lanzador.lanzarHechizo();
        }

        Guerrero gExtra = new Guerrero("Emilio", 10, 140);
        gExtra.entrenar(5);
        gExtra.entrenar("hacha", 3);
        paladin1.curarAliado();
    }
}