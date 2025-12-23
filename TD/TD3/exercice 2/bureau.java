import java.util.HashSet;

public class bureau extends agence{
    private HashSet<garage> garages;
    private int nbGarages;
    private HashSet<commercial> commerciaux;
    private int nbCommerciaux;

    public bureau(String nom, String tel) {
        super(nom, tel);
        this.garages = new HashSet<garage>(4);
        this.nbCommerciaux = 0;
        this.commerciaux = new HashSet<commercial>();
        this.nbCommerciaux = 0;
    }


    public int getNbGarages() {
        return this.nbGarages;
    }

    public void setNbGarages(int nbGarages) {
        this.nbGarages = nbGarages;
    }

    public int getNbCommerciaux() {
        return this.nbCommerciaux;
    }

    public void setNbCommerciaux(int nbCommerciaux) {
        this.nbCommerciaux = nbCommerciaux;
    }


    public HashSet<garage> getGarages() {
        return this.garages;
    }

    public void setGarages(HashSet<garage> garages) {
        this.garages = garages;
    }

    public HashSet<commercial> getCommerciaux() {
        return this.commerciaux;
    }

    public void setCommerciaux(HashSet<commercial> commerciaux) {
        this.commerciaux = commerciaux;
    }

    public int taillePersonnel() {
        return super.taillePersonnel() + this.getNbCommerciaux();
    }

    public void ajoutGarage(garage G) {
        if (this.garages.size() < 4) {
            this.garages.add(G);
            this.nbGarages ++;
        }
    }

    public void retraitGarage(garage G) {
        this.garages.remove(G);
    }

    public int nbGarage() {
        return this.garages.size();
    }

    @Override
    public int nbMecaniciens() {
        int x = 0;
        for (garage garage : garages) {
            x += garage.nbMecaniciens();
        }
        return x;
    }

    public int taillePersonnelNonAdministatif(){
        return this.taillePersonnel() - super.taillePersonnel();
    }

    public void ajoutCommercial(commercial C) {
        this.commerciaux.add(C);
        this.nbCommerciaux ++;
    }
}
