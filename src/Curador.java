import java.sql.SQLOutput;

public class Curador extends Personaje {

    public Curador(String nombre, int vida, int poder) {
        super(nombre, vida, poder);
    }

    @Override
    public void atacar(Personaje aliado) {
        System.out.println(getNombre() + " Está curando a " + aliado.getNombre());
        aliado.setVida(aliado.getVida() + getPoder());
    }
}
