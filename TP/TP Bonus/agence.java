import java.util.ArrayList;

public class agence {
    private String nom;
    private String tel;
    private int nbAdministratif;
    private ArrayList<administratif> administratifs;
    public String commentaire;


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

    public int getNbAdministratif() {
        return this.nbAdministratif;
    }

    public void setNbAdministratif(int nbAdministratif) {
        this.nbAdministratif = nbAdministratif;
    }

    public String getCommentaire() {
        return this.commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public agence(String nom, String tel, String commentaire) {
        this.nom = nom;
        this.tel = tel;
        this.nbAdministratif = 0;
        this.administratifs = new ArrayList<administratif>();
        this.commentaire = commentaire;
    }
    
    public int taillePersonnel() {
        return this.getNbAdministratif();
    }

    //Bureau de location – Angers – 0241123456 – 4 adm – 5 comm
    //Garage – Angers sud ­ 0241234567 – 1 adm – 6 meca

    public String afficherAgence() {
        return this.getNom() + " - " + " tel : " + this.getTel() + " - " + this.getNbAdministratif() + " adm  - ";
    }

    /*Écrire une méthode  categorie()  qui retourne un entier représentant la catégorie de l’agence. Les 
    agences de catégorie 1 sont celles employant moins de 10 personnes, les agences de catégorie 2 sont 
    celles en employant 10 à 19, et les agences de catégorie 3 sont celles en employant 20 ou plus. Cette 
    méthode ne devra être définie que dans une seule classe.*/

    public int categorie() {
        if (this.taillePersonnel() < 10) {
            return 1;
        }else if(this.taillePersonnel() > 10 && this.taillePersonnel() < 20){
            return 2;
        }else{
            return 3;
        }
    }

    public agence compareTo(agence A) {
        if (this.taillePersonnel() > A.taillePersonnel()) {
            return this;
        }else{
            return A;
        }
    }
    
}
