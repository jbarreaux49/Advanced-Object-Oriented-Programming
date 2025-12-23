public class moto extends vehicule{

    public moto (String marque,int puissance){
        super(marque, puissance);
    }

    public void demarer(){
        System.out.println(this.marque + " fais vroum vroum comme une moto");
    }
}
