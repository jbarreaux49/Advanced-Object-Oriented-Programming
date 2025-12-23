package Region;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;

public class IORegion {
    public static ArrayList<Region> lire(String filename) throws IOException {
        BufferedReader in = null;
        ArrayList<Region> A = new ArrayList<Region>();
        ArrayList<String[]> list = new ArrayList<String[]>();
        try {
            in = new BufferedReader(new FileReader(filename));
            String ligne = null;
            while ((ligne = in.readLine()) != null) {
                list.add(ligne.split(","));
            }
            list.forEach(e -> {
                if ("Region".equals(e[0])) {
                    Region R = new Region(e[0], e[1], Integer.parseInt(e[2]), Integer.parseInt(e[3]),
                            Integer.parseInt(e[4]), Integer.parseInt(e[5]));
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

    public static void save(ArrayList<Region> A, String filename) throws IOException {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(filename));
            for (Region R : A) {
                out.println(R.getType() + "," + R.getNom() + "," + R.getPOP() + "," + R.getPIB() + "," + R.getNbCommune() + "," + R.getSuperficie());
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
