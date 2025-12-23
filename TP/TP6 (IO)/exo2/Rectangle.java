public class Rectangle extends Forme {
    private int longueur;
    private int largeur;
    
    public Rectangle(int x,int y, int longueur, int largeur) {
        super(x, y);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public int getLongueur() {
        return this.longueur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    public int getLargeur() {
        return this.largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    @Override
    public String toString() {
        return " rectangle " + this.largeur + " " + this.longueur + " " + this.getX() + " " + this.getY();
    }

}
