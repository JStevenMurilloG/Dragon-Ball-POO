public class Saiyajin extends Personaje{

    public Saiyajin(String nombre, int vida, int poder) {
        super(nombre, vida, poder);
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(getNombre() + " Está atacando a " + enemigo.getNombre() + " Con un kamehameha triple");
        enemigo.setVida(enemigo.getVida() - getPoder() * 3);
        setVida(getVida() - 15);
    }

    public void zenkai(){
        setPoder(getVida() + 10);
    }

}
