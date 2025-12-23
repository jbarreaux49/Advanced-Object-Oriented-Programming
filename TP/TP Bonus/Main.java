/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        garage G1 = new garage("nom", "0", "commentaire");
        garage G2 = new garage("nom", "0", "commentaire");
        garage G3 = new garage("nom", "0", "commentaire");
        garage G4 = new garage("nom", "0", "commentaire");
        garage G5 = new garage("nom", "0", "commentaire");

        bureau B = new bureau("nom", "tel", "commentaire");
        B.ajoutGarage(G1);
        B.ajoutGarage(G2);
        B.ajoutGarage(G3);
        B.ajoutGarage(G4);

        B.afficherGarages(1);
    }
    

}