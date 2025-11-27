import org.w3c.dom.ls.LSOutput;

public class Main {


    public static void main(String[] args) {

        Heroe gohan = new Heroe("Gohan", 100, 20);
        Villano cell = new Villano("Cell", 100, 30);
        Curador supremoKaio = new Curador("Supremo Kaio", 100, 5);
        Saiyajin goku = new Saiyajin("Goku", 100, 20);

        goku.atacar(cell);
        cell.atacar(goku);

        imprimirInfo(cell.mostrarInfo()+"\n"+
                goku.mostrarInfo());

        cell.atacar(goku);

        imprimirInfo(goku.mostrarInfo());

        gohan.atacar(cell);
        cell.atacar(gohan);

        imprimirInfo(cell.mostrarInfo()+"\n"+
                gohan.mostrarInfo());
    }

    public static void imprimirInfo(String info){
        System.out.println(info);
    }


}
