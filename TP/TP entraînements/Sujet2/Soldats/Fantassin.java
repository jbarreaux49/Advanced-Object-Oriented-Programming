package Soldats;
import Armes.Epee;

public class Fantassin extends Unite{

    public Fantassin() throws IllegalArgumentException {
        super(15,100,new Epee());
    }

}
