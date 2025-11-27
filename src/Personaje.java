public class Personaje {

    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getPoder() {
        return poder;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }

    public void atacar(Personaje enemigo){
        enemigo.setVida(enemigo.getVida()-this.poder);
    }

    public String mostrarInfo(){
        return "El personaje " + this.nombre + " tiene vida: " + this.vida + " y poder: " + this.poder;
     }



}
