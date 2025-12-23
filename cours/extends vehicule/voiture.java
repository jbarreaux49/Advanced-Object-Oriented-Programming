public class voiture extends vehicule {

    public voiture(String marque, int puissance){
        super(marque, puissance);
    }

    public void demarer(){
        System.out.println(this.marque + " fais vroum vroum comme une voiture");
    }
}
