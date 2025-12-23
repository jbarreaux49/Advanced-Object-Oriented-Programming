package Armes;
import Soldats.Unite;

public class Pistolet implements Arme{
    public int porter(){
        return 4;
    }
    public int degats(){
        return 5;
    }
    public void utiliser(Unite U){
        U.setPdv(U.getPdv() - this.degats());
    }
}
