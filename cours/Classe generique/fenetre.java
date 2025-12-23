public class fenetre extends graphique {
    String bandeau;

    public void visualiser() {
        System.out.println("fenetre");
    }

    public void effacer() {
        this.setX1(0);
        this.setX2(0);
        this.setY1(0);
        this.setY2(0);
    }

}
