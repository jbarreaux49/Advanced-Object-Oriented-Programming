public class Matrice {
    private Object[][] matrice;
    private int nbObject;
    private int nbColonnes;
    private int nbLignes;

    public Matrice(int nbColonnes, int nbLignes) {
        this.nbObject = 0;
        this.nbColonnes = nbColonnes;
        this.nbLignes = nbLignes;
        this.matrice = new Object[this.nbColonnes][this.nbLignes];
    }

    public boolean estRempli() {
        return this.nbObject == this.nbColonnes * this.nbLignes;
    }

    public void ajoutDansMatrice(Object O) {
        if (!this.estRempli()) {
            this.nbObject++;
            for (int i = 0; i < this.nbColonnes; i++) {
                for (int j = 0; j < this.nbLignes; j++) {
                    if (this.matrice[i][j] == null) {
                        this.matrice[i][j] = O;
                        break;
                    }
                }
            }
        }
    }

    public boolean ObjectIsInTab(Object O) {
        for (int i = 0; i < this.nbColonnes; i++) {
            for (int j = 0; j < this.nbLignes; j++) {
                if (matrice[i][j] == O) {
                    return true;
                }
            }
        }

        return false;
    }

    public void enlevePassager(Object O) {
        if (ObjectIsInTab(O)) {
            this.nbObject--;
            for (int i = 0; i < this.nbColonnes; i++) {
                for (int j = 0; j < this.nbLignes; j++) {
                    if (this.matrice[i][j] == O) {
                        this.matrice[i][j] = null;
                        break;
                    }
                }
            }
        }
    }

}
