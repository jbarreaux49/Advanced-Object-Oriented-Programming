import java.io.IOException;
import java.util.ArrayList;

public interface IOForme {
    public ArrayList<Forme> lire(String filename) throws IOException;
    public void ecrire(ArrayList<Forme> formes, String filename) throws IOException;
}
