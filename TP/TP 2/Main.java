/**
 * class main
 */
public class Main {
    public static void main(String[] args) {
        batiment B1 = new batiment("adresse", 12);
        batiment B2 = new batiment("adresse2", 182);
        batiment B3 = new batiment("adress3", 129);
        quartier Q = new quartier();
        Q.ajoutBatiment(B1);
        Q.ajoutBatiment(B2);
        Q.ajoutBatiment(B3);
        Q.afficheQuartier();
        System.out.println(Q.plusGrandBatiement());
    }
}