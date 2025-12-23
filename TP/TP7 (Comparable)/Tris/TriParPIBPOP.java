package Tris;

import java.util.Comparator;

import Region.*;

public class TriParPIBPOP implements Comparator<Region> {
    public TriParPIBPOP() {
    }

    public int compare(Region a, Region b) {
        double PIBparHabDeA =  a.getPIB() * 1000000 / a.getPOP();
        double PIBparHabDeb =  b.getPIB() * 1000000 / b.getPOP();
        int result = (int) (PIBparHabDeA - PIBparHabDeb);
        return result;
    }
}
