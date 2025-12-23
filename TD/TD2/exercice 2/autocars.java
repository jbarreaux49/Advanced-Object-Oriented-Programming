public class autocars extends utilitaire {
    private int nbrVoyageur;

    public autocars(int nbrVoyageur, double volume, String modele, int dateAchat, double prixAchat, String immat,
            String permis) {
        super(volume, modele, dateAchat, prixAchat, immat, permis);
        this.nbrVoyageur = nbrVoyageur;
    }

    public int getNbrVoyageur() {
        return this.nbrVoyageur;
    }

    public void setNbrVoyageur(int nbrVoyageur) {
        this.nbrVoyageur = nbrVoyageur;
    }

    public boolean peutTransporterPassagers(int nbrPassager,double volumeParPassager) { // volume moyen des bagages par passagers
        return this.getNbrVoyageur() >= nbrPassager && this.peutTransporterVolume(nbrPassager * volumeParPassager);
    }

    public double coutLocation() {
        if (this.nbrVoyageur > 40) {
            return super.coutLocation() + 50;
        } else {
            return super.coutLocation();
        }
    }

    public void afficher() {
        super.afficher();
        System.out.println("Nombre de voyageur : " + this.getNbrVoyageur());
    }
}
