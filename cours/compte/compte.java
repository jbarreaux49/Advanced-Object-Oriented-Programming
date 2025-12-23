public class compte {

    double credit;
    double debit;

    public compte() { // Constructeur d'instance sans paramètre
        this.credit = 0;
        this.debit = 0;
    }

    public compte(double credit,double debit) { // Constructeur avec deux parametres
        this.credit = credit;
        this.debit = debit;
    }

    private double getCredit() { // le getter du credit en private car on ne s'en sert qu'a l'înterieur de compte
        return this.credit;
    }

    private double getDebit() { // getter du débit en private aussi
        return this.debit;
    }

    public double getSolde() { // renvoie le solde
        return this.getCredit() - this.getDebit();
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }
    public void setDebit(double debit) {
        this.debit = debit;
    }

    public void deposerArgent(double somme) { // ajout d'agent au crédit
        this.credit += somme;
    }

    public void retirerArgent(double somme) { // retirer argent au débit
        this.debit += somme;
    }

    public void virerArgent(double somme, compte compteReceveur) { // envoie de l'argent a un autre compte
        this.retirerArgent(somme);
        compteReceveur.deposerArgent(somme);;
    }

    public void message() { // affiche un message avec la methode getSolde
        System.out.println("Votre solde est de " + this.getSolde());
    }
}

