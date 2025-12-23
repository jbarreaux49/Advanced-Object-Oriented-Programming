public class CompteEpargne extends Compte{
    private double taux;

    public CompteEpargne(double debit, double credit, double taux) {
        super(credit, debit);
        this.taux = taux;
    }

    @Override
    public void deposer(double somme) throws CompteException {
        if (somme > 0) {
            this.setCredit(this.getCredit() + somme - 1);
        } else {
            throw new CompteException(1, "deposer");
        }
    }
}
