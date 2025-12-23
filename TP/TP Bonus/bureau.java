import java.util.ArrayList;

public class bureau extends agence {
    private int nbCommerciaux;
    private ArrayList<commercial> commerciaux;
    private ArrayList<garage> garages;


    public int getNbCommerciaux() {
        return this.nbCommerciaux;
    }

    public void setNbCommerciaux(int nbCommerciaux) {
        this.nbCommerciaux = nbCommerciaux;
    }


    public bureau(String nom, String tel, String commentaire) {
        super(nom, tel, commentaire);
        this.nbCommerciaux = 0;
        this.commerciaux = new ArrayList<commercial>();
        this.garages = new ArrayList<garage>();
    }

    public int getNbDeGarage() {
        return this.garages.size();
    }
    
    @Override
    public int taillePersonnel() {
        return super.taillePersonnel() + this.getNbCommerciaux();
    }

    public void ajoutGarage(garage G) {
        try {
            if (garages.size() <= 3) {
                garages.add(G);
            }else{
               throw new exceptionGarage(this.getNbDeGarage());
            }
        } catch (exceptionGarage e) {
            e.printStackTrace();
            System.out.println("Erreur d'ajout de garage, il y en a déja " + e.getNbDeGarage());
        }
    }

    public void retraitGarage(garage G)
    {
        if (this.getNbDeGarage() > 0) {
            this.garages.remove(G);
        }   
    }

    public int nbMecaniciens() {
        int x = 0;
        for (garage G : this.garages) {
            x += G.nbMecaniciens();
        }
        return x;
    }

    //Bureau de location – Angers – 0241123456 – 4 adm – 5 comm

    public void afficherBureau() {
        System.out.println("Bureau de location - " + super.afficherAgence() + this.getNbCommerciaux() + " comm");
    }

    public void afficherGarages(int cat) {
        for (garage G : this.garages) {
            if (G.categorie() >= cat) {
                G.afficherGarage();
            }
        }
    }

}
