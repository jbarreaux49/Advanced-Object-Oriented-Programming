public class immeuble extends batiment{
    private int nbAppart;

    public immeuble(int nbAppart,String adresse, int surfaceHabitable) {
        super(adresse, surfaceHabitable);
        this.nbAppart = nbAppart;
    }

    public int getNbAppart() {
        return this.nbAppart;
    }

    public void setNbAppart(int nbAppart) {
        this.nbAppart = nbAppart;
    }

    public String toString() {
        return super.toString() + " nbAppart : " + this.getNbAppart();
    }
}
