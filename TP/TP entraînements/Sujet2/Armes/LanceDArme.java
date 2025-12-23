package Armes;
import Soldats.Unite;

public class LanceDArme implements Arme{
    public int porter(){
        return 2;
    }
    public int degats(){
        return 7;
    }
    public void utiliser(Unite U){
        U.setPdv(U.getPdv() - this.degats());
    }
}
