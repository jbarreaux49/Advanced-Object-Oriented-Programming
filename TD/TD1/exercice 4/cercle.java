public class cercle extends figures {
    private double diametre;
    private double rayon;

    public cercle(double diametre, double centreX, double centreY) {
        super(centreX, centreY);
        this.diametre = diametre;
        this.rayon = this.diametre / 2;
    }

    public double getDiametre() {
        return this.diametre;
    }

    public void setDiametre(double diametre) {
        this.diametre = diametre;
    }


    public double getRayon() {
        return this.rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

    public double perimetre() { // circonference
        return 2 * this.rayon * 3.14;
    }

    public double surface() {
        return 3.14 * this.rayon * this.rayon;
    }
}
