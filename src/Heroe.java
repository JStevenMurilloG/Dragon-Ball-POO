public class Heroe extends Personaje{

    public Heroe(String nombre, int vida, int poder) {
        super(nombre, vida, poder);
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(getNombre() + " Está atacando a" + enemigo.getNombre() + " Con un kamehameha");
        enemigo.setVida(enemigo.getVida() - getPoder());
    }


}
