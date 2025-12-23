// produit => habillement => habilMode

public class vetementMode extends vetement {
    private String saison;

    public vetementMode(String saison,String nom,int prix,String pays,int taille,String type) {
        super(nom, prix, type, pays, taille);
        this.saison = saison;
    }

    public void montrer() {
        System.out.println(this.taille + " " + this.saison);
    }
}
