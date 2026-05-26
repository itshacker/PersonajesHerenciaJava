public class Guerrero extends Personaje {

    public Guerrero(String nombre , int nivel , double puntosVida) {
        super(nombre, nivel , puntosVida);
    }
    @Override
    public void realizarAccion(){
        System.out.println("atacando");
    }
    public void entrenar(int horas) {
        System.out.println("El guerrero ha entrenado en el cuartel durante " + horas + " horas");
    }

    public void entrenar(String arma, int horas) {
        System.out.println("El guerrero ha practicado con " + arma + " durante " + horas + " horas");
    }
}

