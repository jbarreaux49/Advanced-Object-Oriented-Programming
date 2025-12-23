/**
 * vehicule (String modele, int dateAchat, double prixAchat, String immat,
 * String permis) => voituresDeTourisme (bool autoradio)
 * vehicule => utilitaire (double volume) => autocars (int nbrVoyageur)
 */
public class Main {
    public static void main(String[] args) {
        voitureTourisme V1 = new voitureTourisme(true, "Twingo", 2005, 10000, "1234 TZ 49", "permis B");
        V1.afficher();
        System.out.println(V1.coutLocation());
        utilitaire CA1 = new utilitaire(5, "J9", 2017, 20000, "2345 FA 49", "permis B");
        System.out.println(CA1.coutLocation());
        System.out.println(CA1.peutTransporterVolume(4));
        autocar AU1 = new autocar(53, 3, "FR1", 2020, 90000, "3456 IJ 49", "permis D");
        System.out.println(AU1.peutTransporterPassagers(40, 0.1));
    }
}