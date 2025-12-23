public class PileATableau implements Pile {
    private Object[] T;
    private int taille;

    public PileATableau(int NMAX) {
        this.taille = 0;
        T = new Object[NMAX];
    }

    public void empile(Object O){
        this.taille ++;
        this.T[this.taille] = O;
    }

    public boolean pileVide() {
        return this.taille == 0;
    }

    public void depile() {
        if (!this.pileVide()) {
            this.taille--;
        }
    }

    public Object sommet() {
        if (pileVide()) {
            return null;
        }else{
            return T[this.taille];
        }
    }

    public int viderEtSommerEntier() {
        Integer x = 0;
        while (!pileVide()) {
            if (T[this.taille] instanceof Integer) {
                x += (int)T[this.taille];
            }
            this.depile();
        }
        return x;
    }
}
