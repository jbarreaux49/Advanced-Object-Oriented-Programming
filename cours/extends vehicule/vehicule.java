public abstract class vehicule {
    protected String marque;
    protected int puissance;
    private static String carteGrise; // accessible que dans la classe vehicule car static
    
    public vehicule(String marque, int puissance) {
        this.marque = marque;
        this.puissance = puissance;
    }

    public String getMarque() {
        return this.marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getPuissance() {
        return this.puissance;
    }

    public void setPuissance(int puissance) {
        this.puissance = puissance;
    }

    abstract void demarer();

    public void avancer(){
        System.out.println(this.marque + " avance");
    }
}
