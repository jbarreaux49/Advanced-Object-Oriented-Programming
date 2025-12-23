import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;

public class IOFormeTexte implements IOForme {
    public ArrayList<Forme> lire(String filename) throws IOException {
        BufferedReader in = null;
        ArrayList<Forme> A = new ArrayList<Forme>();
        ArrayList<String[]> list = new ArrayList<String[]>();
        try {
            in = new BufferedReader(new FileReader(filename));
            String ligne = null;
            while ((ligne = in.readLine()) != null) {
                list.add(ligne.split(" "));
            }
            list.forEach(e -> {
                if (e.length == 3) {
                    Cercle C = new Cercle(Integer.parseInt(e[0]), Integer.parseInt(e[1]), Integer.parseInt(e[2]));
                    A.add(C);
                } else if (e.length == 4) {
                    Rectangle R = new Rectangle(Integer.parseInt(e[0]), Integer.parseInt(e[1]), Integer.parseInt(e[2]),
                            Integer.parseInt(e[3]));
                    A.add(R);
                }
            });
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            in.close();
        }
        return A;
    }

    public void ecrire(ArrayList<Forme> A, String filename) throws IOException {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(filename,true));
            for (Forme F : A) {
                if (F instanceof Rectangle) {
                    Rectangle R = (Rectangle) F;
                    out.println(R.getX() + " " + R.getY() + " " + R.getLargeur() + " " + R.getLongueur());
                }else if (F instanceof Cercle) {
                    Cercle C = (Cercle) F;
                    out.println(C.getX() + " " + C.getY() + " " + C.getRayon());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }
}
