public class Cercle extends FormeGeometrique{
    private Point centre;
    private float rayon;

    public Cercle(float x, float y, float rayon, String nom) {
        super(nom);
        this.centre = new Point(x, y);
        this.rayon = rayon;
    }

    public double perimetre(){
        return 2*3.14*this.rayon;
    }


    public Point getCentre() {
        return this.centre;
    }

    public void setCentre(Point centre) {
        this.centre = centre;
    }

    public float getRayon() {
        return this.rayon;
    }

    public void setRayon(float rayon) {
        this.rayon = rayon;
    }



    @Override
    public String toString() {
        return "{" +
            " centre='" + this.centre.toString() + "'" +
            ", rayon='" + getRayon() + "'" +
            "}";
    }


}
