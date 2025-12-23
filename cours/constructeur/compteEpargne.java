public class compteEpargne extends compte {
    private double taux;

    public compteEpargne(double taux, double debit, double credit) { // constructeur a 3 param appelle construc de compte a 2 params
        super(credit, debit); // compte(credit,debit);
        this.taux = taux;
    }

    public compteEpargne(){ // constructeur a 0 param appelle construc de compte a 0 param
        super(); // compte();
        this.taux = 0.05;
    }

    public double getTaux() {
        return this.taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }
    
    public double getSolde() {
        return super.getSolde(); // Super utilise la methode de la classe mère => on utilise dans le cas ou les methode on le meme nom
    }    
}
