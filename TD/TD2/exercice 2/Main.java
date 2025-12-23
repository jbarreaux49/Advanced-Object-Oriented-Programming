/**
 * vehicule (String modele, int dateAchat, double prixAchat, String immat,
 * String permis) => voituresDeTourisme (bool autoradio)
 * vehicule => utilitaire (double volume) => autocars (int nbrVoyageur)
 */
public class Main {
    public static void main(String[] args) {
        autocars A = new autocars(5, 4, "modele", 2001, 250, "immat", "permis");
        A.afficher();
    }
}