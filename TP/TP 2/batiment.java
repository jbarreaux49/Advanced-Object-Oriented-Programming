/*
* classe batiment
*/

public class batiment {
    private String adresse;
    private int surfaceHabitable;

    public batiment(String adresse, int surfaceHabitable) {
        this.adresse = adresse;
        this.surfaceHabitable = surfaceHabitable;
    }    

    public String getAdresse() {
        return this.adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getSurfaceHabitable() {
        return this.surfaceHabitable;
    }

    public void setSurfaceHabitable(int surfaceHabitable) {
        this.surfaceHabitable = surfaceHabitable;
    }

    public String toString() {
        return 
            " adresse='" + this.getAdresse() + "'" +
            " surfaceHabitable='" + this.getSurfaceHabitable() + "'";
    }
    
    /*
    * @return int de la surface la plus grande
    * @paramas batiment B représente un objet batiment
    */
    public int comparer(batiment B) {
        if (this.getSurfaceHabitable() > B.getSurfaceHabitable()) {
            return this.getSurfaceHabitable();
        } else {
            return B.getSurfaceHabitable();
        }
    }

    /*    eecrire une méthode categorie() qui retourne un entier représentant la catégorie du batîment.
    Les bâtiments de catégorie 1 sont ceux dont la surface est inférieure à 30m2, les bâtiments
    de catégorie 2 sont ceux dont la surface est comprise entre 30m2 et 70m2, et les bâtiments
    de catégorie 3 sont ceux dont la surface est supérieure à 70m2. 
    */

    public int categorie() {
        if (this.getSurfaceHabitable() < 30) {
            return 1;
        }else if(this.getSurfaceHabitable() >= 30 && this.getSurfaceHabitable() <= 70){
            return 2;
        }else{
            return 3;
        }
    }
}
