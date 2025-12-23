import java.util.HashSet;

abstract class agence {
    private String nom;
    private String tel;
    public String comment;
    private HashSet<administrateur> administrateurs;
    private int nbrAdmin;

    public int getNbrAdmin() {
        return this.nbrAdmin;
    }

    public void setNbrAdmin(int nbrAdmin) {
        this.nbrAdmin = nbrAdmin;
    }

    public agence(String nom, String tel) {
        this.nbrAdmin = 0;
        this.nom = nom;
        this.tel = tel;
        this.administrateurs = new HashSet<administrateur>();
    }


    public HashSet<administrateur> getAdministrateurs() {
        return this.administrateurs;
    }

    public void setAdministrateurs(HashSet<administrateur> administrateurs) {
        this.administrateurs = administrateurs;
    }


    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTel() {
        return this.tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getComment() {
        return this.comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int taillePersonnel() {
        return this.getNbrAdmin();
    }

    public void ajoutAdministateur(administrateur A) {
        this.administrateurs.add(A);
        this.nbrAdmin ++;
    }

    abstract int nbMecaniciens();

    abstract int taillePersonnelNonAdministatif();
}
