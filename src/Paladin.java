public class Paladin extends Personaje implements LanzadorHechizos, Sanador {
    public Paladin (String nombre, int nivel, double puntosVida) {
        super(nombre,nivel, puntosVida);
    }
    @Override
    public void realizarAccion(){
        System.out.println("Realizando accion del paladin");
    }
    @Override public void lanzarHechizo(){
        System.out.println("Lanzando Hechizos a enemigos ");
    }
    @Override
    public void curarAliado(){
        System.out.println("Curando aliados ");
    }
}