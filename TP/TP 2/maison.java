//Ecrivez une classe Maison héritant de Batiment avec les variables nbPieces et surface-
//Jardin. Ecrivez le constructeur Maison(String adresse, int surfaceHabitable, int surface-
//Jardin, int nbPieces)

public class maison extends batiment {
    private int nbPieces;
    private int surfaceJardin;

    public maison(int nbPieces, int surfaceJardin,String adresse, int surfaceHabitable) {
        super(adresse, surfaceHabitable);
        this.nbPieces = nbPieces;
        this.surfaceJardin = surfaceJardin;
    }

    public int getNbPieces() {
        return this.nbPieces;
    }

    public void setNbPieces(int nbPieces) {
        this.nbPieces = nbPieces;
    }

    public int getSurfaceJardin() {
        return this.surfaceJardin;
    }

    public void setSurfaceJardin(int surfaceJardin) {
        this.surfaceJardin = surfaceJardin;
    }

    public String toString() {
        return super.toString() +
            " nbPieces='" + getNbPieces() + "'" +
            " surfaceJardin='" + getSurfaceJardin() + "'";
    }
    

}
