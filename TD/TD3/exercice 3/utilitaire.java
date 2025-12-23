public class utilitaire extends vehicule {
    private float volume; // m cube

    public utilitaire(float volume,String modele, int dateAchat, float prixAchat, String immat, String permis) {
        super(modele,dateAchat,prixAchat,immat,permis);
        this.volume = volume;
    }

    public float getVolume() {
        return this.volume;
    }

    public void setVolume(float volume) {
        this.volume = volume;
    }

    public boolean peutTransporterVolume (double volume) {
        return this.getVolume() >= volume;
    }

    public void afficher() {
        super.afficher();
        System.out.println("Volume : " + this.getVolume());
    }
}
