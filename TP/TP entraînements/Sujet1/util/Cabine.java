package util;
public class Cabine {
    private int nbColonnes;
    private int rangees;
    private int nbPassagers;
    private Passager[][] passagers;

    public Cabine(int nbColonnes, int rangees) {
        this.nbColonnes = nbColonnes;
        this.rangees = rangees;
        this.nbPassagers = 0;
        this.passagers = new Passager[this.nbColonnes][this.rangees];
    }

    public boolean estRempli() {
        return this.nbPassagers == this.nbColonnes * this.rangees;
    }

    public void ajoutPassager(Passager passager) {
        if (!this.estRempli()) {
            this.nbPassagers++;
            for (int i = 0; i < this.nbColonnes; i++) {
                for (int j = 0; j < this.rangees; j++) {
                    if (this.passagers[i][j] == null) {
                        this.passagers[i][j] = passager;
                        break;
                    }
                }
            }
        }
    }

    public void enlevePassager(Passager passager) {
        this.nbPassagers--;
        for (int i = 0; i < this.nbColonnes; i++) {
            for (int j = 0; j < this.rangees; j++) {
                if (this.passagers[i][j] == passager) {
                    this.passagers[i][j] = null;
                    break;
                }
            }
        }
    }

    public int getNbColonnes() {
        return this.nbColonnes;
    }

    public void setNbColonnes(int nbColonnes) {
        this.nbColonnes = nbColonnes;
    }

    public int getrangees() {
        return this.rangees;
    }

    public void setrangees(int rangees) {
        this.rangees = rangees;
    }

    public int getNbPassagers() {
        return this.nbPassagers;
    }

    public void setNbPassagers(int nbPassagers) {
        this.nbPassagers = nbPassagers;
    }

    public Passager[][] getPassagers() {
        return this.passagers;
    }

    public void setPassagers(Passager[][] passagers) {
        this.passagers = passagers;
    }

}
