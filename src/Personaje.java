public abstract class Personaje {
    protected String nombre;
    protected int nivel;
    protected double puntosVida;

    public Personaje(String nombre, int nivel, double puntosVida) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosVida = puntosVida;
    }
    public abstract void realizarAccion();
}