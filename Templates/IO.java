import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;

public class IO {
    public static ArrayList<Object> lire(String filename) throws IOException {
        BufferedReader in = null;
        ArrayList<Object> A = new ArrayList<Object>();
        ArrayList<String[]> list = new ArrayList<String[]>();
        try {
            in = new BufferedReader(new FileReader(filename));
            String ligne = null;
            while ((ligne = in.readLine()) != null) {
                list.add(ligne.split(","));
            }
            list.forEach(e -> {
                if ("Object".equals(e[0])) {
                    Object R = new Object(e[0], e[1], Integer.parseInt(e[2]));
                    A.add(R);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            in.close();
        }
        return A;
    }

    public static void save(ArrayList<Object> A, String filename) throws IOException {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(filename));
            for (Object R : A) {
                out.println(R.getType() + "," + R.getNom() + "," + R.getPOP());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }

    // import java.io.IOException;
    public static void main(String[] args) {
        try {
            ArrayList<Object> A = IO.lire("./CSV/fileName.csv");
            IO.save(A, "./CSV/fileName.csv");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
