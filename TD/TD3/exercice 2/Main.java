public class Main {
    public static void main(String[] args) {
        garage G = new garage("nom", "tel");
        garage G2 = new garage("nom", "tel");
        garage G3 = new garage("nom", "tel");
        garage G4 = new garage("nom", "tel");
        garage G5 = new garage("nom", "tel");
        bureau B = new bureau("artur", "tel");
        mecanicien M = new mecanicien();
        mecanicien M2 = new mecanicien();
        commercial C = new commercial();
        administrateur A = new administrateur();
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
        B.ajoutCommercial(C);
        B.ajoutAdministateur(A);
        entreprise E = new entreprise();
        E.ajoutAgence(G);
        E.ajoutAgence(G2);
        E.ajoutAgence(B);
        System.out.println(E.taillePersonnelNonAdministatif());
        System.out.println(E.taillePersonnel());

    }
}