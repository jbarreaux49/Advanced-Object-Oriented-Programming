public class vetement extends produit {
    protected int taille;
    protected String type;
    protected String pays;

    public vetement(String nom,int prix, String type,String pays,int taille){
        super(nom, prix);
        this.taille = taille;
        this.type = type;
        this.pays = pays;
    }

    public int getTaille() {
        return this.taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPays() {
        return this.pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }


}
