public class Main {
    public static void main(String[] args) {
        dico lesComptes = new dico(); // classe pas implémenté !
        banque BNP = new banque(lesComptes);
        BNP.ouvrirCompte(001);
        BNP.ouvrirCompte(002,50,0);
        BNP.deposer(001, 100);
        BNP.retirer(001, 50);
        BNP.virerArgent(20, 001, 002);
        double X = BNP.avoirSolde(001); // donne le solde du compte 001
        System.out.println(X);
        System.out.println(BNP.avoirSolde(002));
    }
}
