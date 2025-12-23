public class utilitaire extends vehicule {
    private double volume; // m cube

    public utilitaire(double volume, String modele, int dateAchat, double prixAchat, String immat, String permis) {
        super(modele, dateAchat, prixAchat, immat, permis);
        this.volume = volume;
    }

    public double getVolume() {
        return this.volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public boolean peutTransporterVolume(double volume) {
        return this.getVolume() >= volume;
    }

    public void afficherUtilitaire() {
        System.out.println("Modele du vehicule : " + this.getModele() + " / Immatriculation : " + this.getImmat() + " volume " + this.getVolume());
    }
}
