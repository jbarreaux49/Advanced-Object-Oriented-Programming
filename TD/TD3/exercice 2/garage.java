import java.util.HashSet;

public class garage extends agence{
    private HashSet<mecanicien> mecanos;
    private int nbMecaniciens;

    public garage(String nom, String tel) {
        super(nom, tel);
        this.mecanos = new HashSet<mecanicien>();
        this.nbMecaniciens = 0;
    }

    public HashSet<mecanicien> getMecanos() {
        return this.mecanos;
    }

    public void setNbMecaniciens(int nbMecaniciens) {
        this.nbMecaniciens = nbMecaniciens;
    }


    public void setMecanos(HashSet<mecanicien> mecanos) {
        this.mecanos = mecanos;
    }


    public int taillePersonnel() {
        return super.taillePersonnel() + this.nbMecaniciens();
    }

    public void ajoutMecano(mecanicien M) {
        this.mecanos.add(M);
        this.nbMecaniciens ++;
    }

    public void ajoutBureau(bureau B) {
        if (B.getAdministrateurs().size() < 4) {
            B.ajoutGarage(this);
        }
    }

    public void retraitBureau(bureau B) {
        B.retraitGarage(this);
    }

    @Override
    public int nbMecaniciens() {
        return this.nbMecaniciens;
    }

    public int taillePersonnelNonAdministatif(){
        return this.taillePersonnel() - super.taillePersonnel();
    }
}
