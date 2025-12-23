public class exceptionGarage extends Throwable{
    private int nbDeGarage;

    public exceptionGarage(int nbDeGarage){
        this.nbDeGarage = nbDeGarage;
    }

    public int getNbDeGarage() {
        return this.nbDeGarage;
    }

    public void setNbDeGarage(int nbDeGarage) {
        this.nbDeGarage = nbDeGarage;
    }

}
