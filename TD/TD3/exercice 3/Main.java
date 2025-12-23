/**
 * vehicule (String modele, int dateAchat, double prixAchat, String immat,
 * String permis) => voituresDeTourisme (bool autoradio)
 * vehicule => utilitaire (double volume) => autocars (int nbrVoyageur)
*/
public class Main {
    public static void main(String[] args) {
        autocars A = new autocars(5, 4, "modele", 2001, 250, "immat", "permis");
        voitureTourisme V = new voitureTourisme(true, "modele", 1, 1, "immat", "b");
        vehicule.RAZ();
        utilitaire U = new utilitaire(4, "modele", 4, 4, "immat", "permis");
        System.out.println(A.getId());
        System.out.println(V.getId());
        System.out.println(U.getId());
    }
}