/**
 * graphique
 * 
 * interet du programme => voir comment fonctionne la methode deplacer
 */
abstract class graphique {
    private int X1,X2,Y1,Y2;


    public int getX1() {
        return this.X1;
    }

    public void setX1(int X1) {
        this.X1 = X1;
    }

    public int getX2() {
        return this.X2;
    }

    public void setX2(int X2) {
        this.X2 = X2;
    }

    public int getY1() {
        return this.Y1;
    }

    public void setY1(int Y1) {
        this.Y1 = Y1;
    }

    public int getY2() {
        return this.Y2;
    }

    public void setY2(int Y2) {
        this.Y2 = Y2;
    }

    public void translater(int XX,int YY) {
        this.setX1(this.getX1() + XX);
        this.setX2(this.getX2() + XX);
        this.setY1(this.getY1() + YY);
        this.setY2(this.getY2() + YY);
    }

    abstract void effacer();
    abstract void visualiser();

    public void deplacer(int XX, int YY) {
        this.effacer();
        this.translater(XX,YY);
        this.visualiser();
    }
}