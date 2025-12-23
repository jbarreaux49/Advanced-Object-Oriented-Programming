public class joueur {
    private String nom;
    private double score;

    public joueur(String nom) {
        this.nom = nom;
        this.score = 0;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getScore() {
        return this.score;
    }

    public void setScore(double score) {
        this.score = score;
    }

}
