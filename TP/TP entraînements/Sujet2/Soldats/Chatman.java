package Soldats;
import Armes.Pistolet;

public class Chatman extends Unite {
    private int vie;
    public Chatman() throws IllegalArgumentException {
        super(25,10,new Pistolet());
        this.vie = 9;
    }

    @Override
    public void recevoirDégat(Unite U){
        this.setPdv(this.getPdv() - U.getArme().degats());
        if (this.getPdv() <= 0 && this.vie > 0) {
            this.setPdv(10);
            this.vie --;
        }
    }

    @Override
    public String toString() {
        return this.getClass().getName() + " - Pv : " + this.getPdv() + "; Arme : "
                + this.getArme().getClass().getName() + "; Cout : " + this.getCout() + "; Position : "
                + this.getPosition() + " Vies : " + this.getVie();
    }

    @Override
    public boolean estMort() {
        return this.getPdv() <= 0;
    }

    public int getVie() {
        return this.vie;
    }

    public void setVie(int vie) {
        this.vie = vie;
    }

}
