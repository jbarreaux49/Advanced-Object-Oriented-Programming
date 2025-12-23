public class autocar extends utilitaire {
    private int nbrVoyageur;

    public autocar(int nbrVoyageur, double volume, String modele, int dateAchat, double prixAchat, String immat,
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

    public void afficherAutocar() {
        System.out.println("Modele du vehicule : " + this.getModele() + " / Immatriculation : " + this.getImmat() + " volume " + this.getVolume() + " nbDePassagers " + this.getNbrVoyageur());
    }
}
