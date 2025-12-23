final class autocars extends utilitaire {
    private int nbrVoyageur;
    private float majoration;

    public autocars(int nbrVoyageur, float volume, String modele, int dateAchat, float prixAchat, String immat,
            String permis) {
        super(volume, modele, dateAchat, prixAchat, immat, permis);
        this.nbrVoyageur = nbrVoyageur;
        this.majoration = 50;
    }

    public int getNbrVoyageur() {
        return this.nbrVoyageur;
    }

    public void setNbrVoyageur(int nbrVoyageur) {
        this.nbrVoyageur = nbrVoyageur;
    }

    public float getMajoration() {
        return this.majoration;
    }

    public void setMajoration(float majoration) {
        this.majoration = majoration;
    }

    public boolean peutTransporterPassagers(int nbrPassager,float volumeParPassager) { // volume moyen des bagages par passagers
        return this.getNbrVoyageur() >= nbrPassager && this.peutTransporterVolume(nbrPassager * volumeParPassager);
    }

    public float coutLocation() {
        if (this.nbrVoyageur > 40) {
            return super.coutLocation() + this.majoration;
        } else {
            return super.coutLocation();
        }
    }

    public void afficher() {
        super.afficher();
        System.out.println("Nombre de voyageur : " + this.getNbrVoyageur());
    }
}
