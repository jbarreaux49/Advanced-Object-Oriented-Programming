import java.time.YearMonth;

public class vehicule {
    private String modele;
    private int dateAchat;
    private double prixAchat;
    private String immat;
    private String permis;

    public vehicule(String modele, int dateAchat, double prixAchat, String immat, String permis) {
        this.modele = modele;
        this.dateAchat = dateAchat;
        this.prixAchat = prixAchat;
        this.immat = immat;
        this.permis = permis;
    }

    public String getModele() {
        return this.modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getDateAchat() {
        return this.dateAchat;
    }

    public void setDateAchat(int dateAchat) {
        this.dateAchat = dateAchat;
    }

    public double getPrixAchat() {
        return this.prixAchat;
    }

    public void setPrixAchat(double prixAchat) {
        this.prixAchat = prixAchat;
    }

    public String getImmat() {
        return this.immat;
    }

    public void setImmat(String immat) {
        this.immat = immat;
    }

    public String getPermis() {
        return this.permis;
    }

    public void setPermis(String permis) {
        this.permis = permis;
    }

    public int age() {
        return YearMonth.now().getYear() - this.getDateAchat();
        // 2022 si ecrite en dure
    }

    public double coutLocation() {
        if (this.age() < 1) {
            return this.prixAchat / 200;
        } else {
            return this.prixAchat / 250;
        }
    }

    public void afficher() {
        System.out.println("Modele du vehicule : " + this.getModele() + " / Immatriculation : " + this.getImmat());
    }
}
