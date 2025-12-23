package Avions;
import util.Cabine;
import util.Soute;

public class A320 extends Avion {

    public A320(){
        this.cabine = new Cabine(30, 6);
        this.soute = new Soute(1000);
        this.modele = "A320";
    }

    public void decoller(){
        System.out.println(this.modele + " en vol avec " + this.cabine.getNbPassagers() + " passagers");
    }
}
