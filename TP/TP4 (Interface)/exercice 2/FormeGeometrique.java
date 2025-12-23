public abstract class FormeGeometrique {
    private String nom;

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public FormeGeometrique(String nom) {
        this.nom = nom;
    }

    public abstract double perimetre();
}
