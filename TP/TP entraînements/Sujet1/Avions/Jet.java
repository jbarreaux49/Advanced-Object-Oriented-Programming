package Avions;
import util.Cabine;
import util.Soute;

public class Jet extends Avion {

    public Jet(Cabine C,Soute S) {
        this.cabine = C;
        this.soute = S;
        this.modele = "Jet";
    }

    public void decoller(){
        System.out.println(this.modele + " en vol avec " + this.cabine.getNbPassagers() + " passagers");
    }
    
}
