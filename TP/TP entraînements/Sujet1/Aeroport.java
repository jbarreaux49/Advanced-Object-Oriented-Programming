import Avions.A320;
import Avions.Jet;
import util.Bagage;
import util.Cabine;
import util.Passager;
import util.Soute;

public class Aeroport {
    public static void main(String[] args) {
        A320 A = new A320();
        Jet J = new Jet(new Cabine(5, 10), new Soute(700));
        try {
            A.chargerAvion("./CSV/Avion1.csv");
            A.sauvegarderListeBagages("./CSV/ListeBagage1.csv");
            A.chargerAvion("./CSV/Avion2.csv");
            A.sauvegarderListeBagages("./CSV/ListeBagage2.csv");
            J.ajoutPassager(new Passager("arthur", 3, new Bagage(15)));
            J.ajoutPassager(new Passager("arthur", 3, new Bagage(1)));
            J.ajoutPassager(new Passager("arthur", 3, new Bagage(5)));
            J.ajoutPassager(new Passager("arthur", 3, new Bagage(215)));
            J.ajoutPassager(new Passager("arthur", 3, new Bagage(5)));
            J.sauvegarderListeBagages("./CSV/ListeBagage3.csv");
            A.decoller();
            J.decoller();
        } catch (Exception e) {
            //TODO: handle exception
        }
    }
}
