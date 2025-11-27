import javax.xml.transform.stream.StreamSource;

public class Villano extends Personaje{

    public Villano(String nombre, int vida, int poder) {
        super(nombre, vida, poder);
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(getNombre() + " está lanzando un rayo de poder a " + enemigo.getNombre());
        enemigo.setVida(enemigo.getVida() - getPoder());
        if(enemigo instanceof Saiyajin && enemigo.getVida()<30){
            ((Saiyajin) enemigo).zenkai();
            System.out.println("El saiyayin " + enemigo.getNombre() + " Tuvo un zenkai");
        }

    }

}
