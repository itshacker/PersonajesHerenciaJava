public class Mago  extends Personaje implements LanzadorHechizos{
    public Mago(String nombre , int nivel , double puntosVida) {
        super (nombre,nivel, puntosVida);
    }
    @Override
    public void realizarAccion() {
        System.out.println("Realizando la accion del mago");
    }
    @Override public void lanzarHechizo() {
        System.out.println("invocando una bola de fuego devastadora");
    }
}
