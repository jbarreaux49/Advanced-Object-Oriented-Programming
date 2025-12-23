public class CompteException extends Throwable {
    private int numErreur;
    private String methode;

    public int getNumErreur() {
        return this.numErreur;
    }

    public String getMethode() {
        return this.methode;
    }

    public CompteException(int numErreur, String methode) {
        this.numErreur = numErreur;
        this.methode = methode;
    }

    public void getErrorBanque() {
        if (this.getNumErreur() == 0) {
            System.out.println("Erreur dans la classe compte dans la methode " + this.getMethode());
        } else {
            System.out.println("Erreur dans la classe compte epargne dans la methode " + this.getMethode());
        }
    }
}
