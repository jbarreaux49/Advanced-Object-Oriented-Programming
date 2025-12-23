package src.test;
import java.io.IOException;
import java.util.ArrayList;

import src.exceptions.MediathequeException;
import src.program.Client;
import src.program.Mediatheque;

public class Main {
    public static void main(String[] args) {
        // QUESTION 1
        ArrayList<Mediatheque> G = new ArrayList<Mediatheque>();
        G.add(new Mediatheque("BelleBeille"));
        G.add(new Mediatheque("Saint-Serge"));
        try {
            // QUESTION 2
            G.get(0).ajoutDocFromFile("./src/CSV/biblio1.csv");
            G.get(1).ajoutDocFromFile("./src/CSV/biblio2.csv");

            // QUESTION 3
            for (int i = 1; i < 11; i++) {
                if (i<6) {
                    G.get(0).ajoutClient(new Client("Client" + i));
                }else{
                    G.get(1).ajoutClient(new Client("Client" + i));
                }
            }

            // QUESTION 4
            // G.get(1).afficheDocumentSortedByRef();
            G.get(1).afficheDocumentSortedByPrice();

            // QUESTION 5 
            // G.get(0).supprimerClient(2);
            // G.get(1).supprimerClient(2);

            // QUESTION 6
            // Client C = new Client("id0");
            // C.setId(0);
            // G.get(0).ajoutClient(C);
            // G.get(1).ajoutClient(C);

            // QUESTION 7
            G.get(0).saveConsultable();
            G.get(1).saveConsultable();

            // QUESTION 8
            for (Mediatheque M : G) {
                System.out.println(M.toString());
            }

        } catch (IOException e) {
            e.printStackTrace();
        } catch (MediathequeException e){
            e.printStackTrace();
        }

    }
}
