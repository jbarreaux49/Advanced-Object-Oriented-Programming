/**
 * compte
 * On peut creer plusieur constructeur avec differents parametres
 */
public class compte {
    private double credit;
    private double debit;


    public double getCredit() {
        return this.credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    public double getDebit() {
        return this.debit;
    }

    public void setDebit(double debit) {
        this.debit = debit;
    }
    
    public compte() { // constructeur par defaut
        this.debit = 0;
        this.credit = 100;
    }

    public compte(double credit, double debit) { // constructeur avec deux parametres
        this.credit = credit;
        this.debit = debit;
    }

    public compte(double somme) { // constructeur a 1 parametre
        this.credit = somme;
        this.debit = somme;
    }

    public double getSolde() {
        return this.getCredit() - this.getDebit();
    }
}