package src.util;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import src.program.Consultable;
import src.program.Document;
import src.program.Livre;
import src.program.Video;

import java.io.PrintWriter;
import java.io.FileWriter;

public class IODocuments {
    public static ArrayList<Document> lire(String filename) throws IOException {
        BufferedReader in = null;
        ArrayList<Document> A = new ArrayList<Document>();
        ArrayList<String[]> list = new ArrayList<String[]>();
        try {
            in = new BufferedReader(new FileReader(filename));
            String ligne = null;
            while ((ligne = in.readLine()) != null) {
                list.add(ligne.split(","));
            }
            list.forEach(e -> {
                if ("Livre".equals(e[0])) {
                    Livre R = new Livre(e[1], Double.parseDouble(e[2]), Integer.parseInt(e[3]));
                    A.add(R);
                } else if ("Video".equals(e[0])) {
                    Video R = new Video(e[1], Double.parseDouble(e[2]), e[4]);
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

    public static void save(ArrayList<Consultable> A, String filename) throws IOException {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(filename));
            out.println("Type,Ref,Prix,nbPages,Url");
            for (Consultable R : A) {
                if (R instanceof Livre) {
                    Livre L = (Livre) R;
                    out.println("Livre, " + L.getRef() + "," + L.getPrix() + "," + L.getNbDePages());
                } else if (R instanceof Video) {
                    Video V = (Video) R;
                    out.println("Video, " + V.getRef() + "," + V.getPrix() + ", ," + V.getURL());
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
