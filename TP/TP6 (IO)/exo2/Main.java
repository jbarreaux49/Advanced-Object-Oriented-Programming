import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        IOFormeTexte T = new IOFormeTexte();
        try {
            ArrayList<Forme> A = new ArrayList<Forme>();
            ArrayList<Forme> A2 = new ArrayList<Forme>();
            Rectangle R = new Rectangle(1, 1, 1, 2);
            Cercle C = new Cercle(1,1,1);
            A.add(R);
            A.add(C);
            T.ecrire(A, "./file.txt");
            A2 = T.lire("./file.txt");
            if (A2.size() > 0) {
                for (Forme e : A2) {
                    System.out.println(e.toString());
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
