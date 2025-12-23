public class voitureTourisme extends vehicule {

    private boolean autoradio;

    public voitureTourisme(boolean autoradio, String modele, int dateAchat, double prixAchat, String immat, String permis) {
        super(modele, dateAchat, prixAchat, immat, permis);
        this.autoradio = autoradio;
    }

    public boolean getAutoradio() {
        return this.autoradio;
    }

    public void setAutoradio(boolean autoradio) {
        this.autoradio = autoradio;
    }

    public void ajouterAutoradio() {
        this.setAutoradio(true);
    }

    public void enleverAutoradio() {
        this.setAutoradio(false);
    }

    public void afficher() {
        super.afficher();
        System.out.println("Autoradio : " + this.getAutoradio());
    }

}
