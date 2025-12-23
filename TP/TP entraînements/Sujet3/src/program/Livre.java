package src.program;
public class Livre extends Document {
    private int nbDePages;

    public Livre(String ref, double prix, int nbDePages) {
        super(ref, prix);
        this.nbDePages = nbDePages;
    }


    public int getNbDePages() {
        return this.nbDePages;
    }

    public void setNbDePages(int nbDePages) {
        this.nbDePages = nbDePages;
    }


    @Override
    public String toString() {
        return super.toString() +
            " nbDePages='" + getNbDePages() + "'";
    }

}
