public class Cercle extends Forme {
    private int rayon;

    public Cercle(int x, int y, int rayon) {
        super(x, y);
        this.rayon = rayon;
    }

    public int getRayon() {
        return this.rayon;
    }

    public void setRayon(int rayon) {
        this.rayon = rayon;
    }

    @Override
    public String toString() {
        return " Cercle " + this.rayon + " " + this.getX() + " " + this.getY();
    }

}
