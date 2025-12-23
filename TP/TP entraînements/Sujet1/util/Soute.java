package util;
import java.util.ArrayList;
import java.util.Collections;

public class Soute {
    private ArrayList <Bagage> bagages;
    private int poidsMax;
    private int poidsCourant;

    public Soute(int poidsMax) {
        this.bagages = new ArrayList<Bagage>();
        this.poidsMax = poidsMax;
        this.poidsCourant = 0;
    }

    public boolean peutTransporter(Bagage B){
        return this.poidsCourant + B.getPoids() < this.poidsMax;
    }

    public void ajouterBagage(Bagage B){
        if (this.peutTransporter(B)) {
            bagages.add(B);
            this.poidsCourant += B.getPoids();
        }
    }

    public void enleverBagage(Bagage B){
        if (this.bagages.size() > 0) {
            this.bagages.remove(B);
        }
    }

    public void trierBagages() {
        Collections.sort(this.bagages);
    }

    public void afficheSoute() {
        for (Bagage B : this.bagages) {
            System.out.println(B.toString());
        }
    }


    public ArrayList<Bagage> getBagages() {
        return this.bagages;
    }

    public void setBagages(ArrayList<Bagage> bagages) {
        this.bagages = bagages;
    }

    public int getPoidsMax() {
        return this.poidsMax;
    }

    public void setPoidsMax(int poidsMax) {
        this.poidsMax = poidsMax;
    }

    public int getPoidsCourant() {
        return this.poidsCourant;
    }

    public void setPoidsCourant(int poidsCourant) {
        this.poidsCourant = poidsCourant;
    }


}
