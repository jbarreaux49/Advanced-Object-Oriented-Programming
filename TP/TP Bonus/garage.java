import java.util.ArrayList;

public class garage extends agence {
    private int nbMecaniciens;
    private ArrayList<mecanicien> mecaniciens;


    public int getNbMecaniciens() {
        return this.nbMecaniciens;
    }

    public void setNbMecaniciens(int nbMecaniciens) {
        this.nbMecaniciens = nbMecaniciens;
    }


    public garage(String nom, String tel, String commentaire) {
        super(nom, tel, commentaire);
        this.nbMecaniciens = 0;
        this.mecaniciens = new ArrayList<mecanicien>();
    }

    @Override 
    public int taillePersonnel() {
        return super.taillePersonnel() + this.getNbMecaniciens();
    }
    
    public void ajoutBureau(bureau B) {
        B.ajoutGarage(this);
    }

    public void retraitBureau(bureau B) {
        B.retraitGarage(this);
    }

    public int nbMecaniciens() {
        return this.getNbMecaniciens();
    }

    //Garage – Angers sud ­ 0241234567 – 1 adm – 6 meca
    public void afficherGarage() {
        System.out.println("Garage - " + super.afficherAgence() + this.getNbMecaniciens() + " meca");
    }
}
