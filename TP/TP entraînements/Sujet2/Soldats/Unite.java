package Soldats;
import Armes.Arme;

/**
 * Unite
 */
public abstract class Unite {
    private int cout;
    private int pdv;
    private int position;
    private Arme arme;

    public Unite(int cout, int pdv, Arme arme) {
        this.cout = cout;
        this.arme = arme;
        if (pdv > 0) {
            this.pdv = pdv;
        } else {
            throw new IllegalArgumentException("Pdv invalides");
        }
    }

    public void recevoirDégat(Unite U) {
        if (U.peutAttaquer(this)) {
            U.getArme().utiliser(this);
        }
    }

    public void attaquer(Unite U) {
        if (this.peutAttaquer(U)) {
            U.recevoirDégat(this);
        }
    }

    public boolean peutAttaquer(Unite U) {
        return Math.abs(this.position - U.getPosition()) <= this.getArme().porter();
    }

    @Override
    public String toString() {
        return this.getClass().getName() + " - Pv : " + this.getPdv() + "; Arme : "
                + this.getArme().getClass().getName() + "; Cout : " + this.getCout() + "; Position : "
                + this.getPosition();
    }

    public boolean estMort() {
        return this.getPdv() <= 0;
    }

    public void ramasserArme(Unite U){
        if ((U instanceof Chevalier) == false && U.estMort() && !(this.estMort())) {
            this.setArme(U.getArme());
        }
    }

    // GETTERS AND SETTERS

    public int getCout() {
        return this.cout;
    }

    public void setCout(int cout) {
        this.cout = cout;
    }

    public int getPdv() {
        return this.pdv;
    }

    public void setPdv(int pdv) {
        this.pdv = pdv;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public Arme getArme() {
        return this.arme;
    }

    public void setArme(Arme arme) {
        this.arme = arme;
    }
}