package Tris;
import java.util.Comparator;

import Region.*;

public class TriParDensite implements Comparator<Region> {
    public TriParDensite() {
    }

    public int compare(Region a, Region b) {
        double densiteA =  a.getPOP() / a.getSuperficie();
        double densiteB =  b.getPOP() / b.getSuperficie();
        int result = (int) (densiteA - densiteB);
        return result;
    }
}