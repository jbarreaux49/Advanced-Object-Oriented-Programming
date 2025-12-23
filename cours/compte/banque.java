public class banque {

    private dico lesComptes;

    public banque(dico lesComptes) {
        this.lesComptes = lesComptes;
    }

    public void ouvrirCompte(int numeroCompte) {
        compte C = new compte();
        lesComptes.atput(numeroCompte, C);
    }

    public void ouvrirCompte(int numeroCompte,double credit,double debit) { // deuxieme constructeur avec parametres
        compte C = new compte(credit, debit);
        lesComptes.atput(numeroCompte, C);
    }

    public void deposer(int numeroCompte, double somme) {
        lesComptes.at(numeroCompte).deposerArgent(somme);
    }

    public void retirer(int numeroCompte, double somme) {
        lesComptes.at(numeroCompte).retirerArgent(somme);
    }

    public double avoirSolde(int numeroCompte) {
        return lesComptes.at(numeroCompte).getSolde();
    }

    public void ouvrirCompteEpargne(int numeroCompte, double tauxInteret) {
        compteEpargne CE = new compteEpargne(tauxInteret,numeroCompte);
        lesComptes.atput(numeroCompte, CE);
    }

    public void virerArgent(double somme, int numeroCompteReceveur, int numeroCompteQuiEnvoie) {
        lesComptes.at(numeroCompteQuiEnvoie).virerArgent(somme, lesComptes.at(numeroCompteReceveur));
    }

}
