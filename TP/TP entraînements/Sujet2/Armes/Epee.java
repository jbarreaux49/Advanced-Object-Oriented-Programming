package Armes;
import Soldats.Unite;

public class Epee implements Arme{
    public int porter(){
        return 1;
    }
    public int degats(){
        return 10;
    }
    public void utiliser(Unite U){
        U.setPdv(U.getPdv() - this.degats());
    }
}
