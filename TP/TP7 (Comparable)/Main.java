import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import Region.IORegion;
import Region.Region;
import Tris.*;

public class Main {
    public static void main(String[] args) {
        try {
            ArrayList<Region> A = IORegion.lire("./CSV/regions.csv");

            // Tri les regions par noms
            Collections.sort(A);
            IORegion.save(A, "./CSV/regionsParNom.csv");
            System.out.println("Tri par nom");
            for (Region region : A) {
                System.out.println(region.toString());
            }

            // Tri les régions par PIB par hab
            TriParPIBPOP T = new TriParPIBPOP();
            Collections.sort(A, T);
            IORegion.save(A, "./CSV/regionsParPib.csv");
            System.out.println("Tri par PIB/habitant");
            for (Region region : A) {
                System.out.println(region.toString());
            }

            // Tri les région par densité de population
            TriParDensite T2 = new TriParDensite();
            Collections.sort(A, T2);
            IORegion.save(A, "./CSV/regionsParDensite.csv");
            System.out.println("Tri par densité de population");
            for (Region region : A) {
                System.out.println(region.toString());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
