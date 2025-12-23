public class Compte {
    private double credit;
    private double debit;

    public Compte(double credit, double debit) {
        this.credit = credit;
        this.debit = debit;
    }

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

    public void deposer(double somme) throws CompteException {
        if (somme > 0) {
            this.credit += somme;
        } else {
            throw new CompteException(0, "deposer");
        }

    }

    public void retirer(double somme) throws CompteException {
        if (somme > 0) {
            this.credit += somme;
        } else {
            if (this instanceof CompteEpargne) {
                throw new CompteException(1, "retirer");
            } else {
                throw new CompteException(0, "retirer");
            }
        }
    }
}