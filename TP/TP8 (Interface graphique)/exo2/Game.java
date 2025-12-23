public class Game {
    private int[][] grille;
    private int tour;
    private String winner;

    public Game() {
        grille = new int[3][3];
        tour = 1;
    }

    public boolean ligne() {
        for (int i = 0; i < 3; i++) {
            if ((grille[i][0] == grille[i][1] && grille[i][1] == grille[i][2]) && grille[i][0] != 0) {
                if (grille[i][0] == 1) {
                    winner = "x";
                } else {
                    winner = "o";
                }
                return true;
            }
        }
        return false;
    }

    public boolean colonne() {
        for (int i = 0; i < 3; i++) {
            if ((grille[0][i] == grille[1][i] && grille[1][i] == grille[2][i]) && grille[0][i] != 0) {
                if (grille[0][i] == 1) {
                    winner = "x";
                } else {
                    winner = "o";
                }
                return true;
            }
        }
        return false;
    }

    public boolean diagonal() {
        if (grille[0][0] == grille[1][1] && grille[1][1] == grille[2][2] && grille[0][0] != 0) {
            if (grille[0][0] == 1) {
                winner = "x";
            } else {
                winner = "o";
            }
            return true;
        }
        if (grille[0][2] == grille[1][1] && grille[1][1] == grille[2][0] && grille[0][2] != 0) {
            if (grille[0][2] == 1) {
                winner = "x";
            } else {
                winner = "o";
            }
            return true;
        }
        return false;
    }

    public boolean gagne() {
        return this.ligne() || this.colonne() || this.diagonal();
    }

    public void affiche() {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[0].length; j++) {
                System.out.print(grille[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void jouer(int x, int y) {
        if (!nulle()) {
            if (!gagne()) {
                if (grille[x][y] == 0 && tour == 1) {
                    grille[x][y] = 1;
                    this.tour = 2;
                    if (gagne()) {
                        System.out.println("Le gagnant est  le joueur " + winner);
                    }
                    if (nulle()) {
                        System.out.println("La partie est nulle");
                    }
                } else if (grille[x][y] == 0 && tour == 2) {
                    grille[x][y] = 2;
                    this.tour = 1;
                    if (gagne()) {
                        System.out.println("Le gagnant est  le joueur " + winner);
                    }
                    if (nulle()) {
                        System.out.println("La partie est nulle");
                    }
                }
            }
        }
        this.affiche();
    }

    public boolean nulle() {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[0].length; j++) {
                if (grille[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public int[][] getGrille() {
        return this.grille;
    }

    public void setGrille(int[][] grille) {
        this.grille = grille;
    }

    public int getTour() {
        return this.tour;
    }

    public void setTour(int tour) {
        this.tour = tour;
    }


    public String getWinner() {
        return this.winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }


}
