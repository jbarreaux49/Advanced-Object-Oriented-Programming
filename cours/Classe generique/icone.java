public class icone extends graphique{
    double tableauPixel;

    public void visualiser() {
        System.out.println("icone");
    }

    public void effacer() {
        this.setX1(0);
        this.setX2(0);
        this.setY1(0);
        this.setY2(0);
    }
}
