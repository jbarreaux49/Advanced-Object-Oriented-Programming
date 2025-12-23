public class Main {
    public static void main(String[] args) {
        garage G = new garage("nom", "tel");
        garage G2 = new garage("nom", "tel");
        garage G3 = new garage("nom", "tel");
        garage G4 = new garage("nom", "tel");
        garage G5 = new garage("nom", "tel");
        bureau B = new bureau("nom", "tel");
        mecanicien M = new mecanicien();
        mecanicien M2 = new mecanicien();
        G.ajoutMecano(M);
        G.ajoutMecano(M2);
        G2.ajoutMecano(M);
        G2.ajoutMecano(M2);
        G5.ajoutMecano(M);
        G5.ajoutMecano(M2);
        B.ajoutGarage(G);
        G2.ajoutBureau(B);
        B.ajoutGarage(G3);
        B.ajoutGarage(G4);
        B.ajoutGarage(G5);
        System.out.println(B.nbMecaniciens());

    }
}