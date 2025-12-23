public class rectangle extends figures {
    private double longueur;
    private double largeur;

    public rectangle (double longueur, double largeur, double centreX, double centreY) {
        super(centreX, centreY);
        this.longueur = longueur;
        this.largeur = largeur;        
    }

    public void setLongueur (double longueur) {
        this.longueur = longueur;
    }

    public double getLongueur () {
        return this.longueur;
    }

    public double getLargeur() {
        return this.largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }

    public double perimetre() {
        return 2 * (this.largeur + this.longueur);
    }

    public double surface() {
        return this.largeur * this.longueur;
    }
}