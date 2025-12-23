import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Poisson P = new Poisson(1, 1);
        Oiseau O1 = new Oiseau(1, 1);
        Oiseau O2 = new Oiseau(1, 1);
        Animal[] tab = {P,O1,O2};
        for (Animal animal : tab) {
            animal.manger();
        }

        Avion A = new Avion();
        Oiseau O3 = new Oiseau(1, 1);
        Poulet P2 = new Poulet(1, 1);

        ArrayList<Volant> volant = new ArrayList<Volant>();
        volant.add(A);
        volant.add(O3);
        volant.add(P2);
        for (Volant O : volant) {
            O.voler();
        }
    }
}
