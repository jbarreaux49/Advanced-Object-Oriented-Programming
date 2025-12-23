package Avions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import util.Bagage;
import util.Cabine;
import util.Passager;
import util.Soute;

import java.io.PrintWriter;
import java.io.FileWriter;

/**
 * La classe Avion defini les avion 
 * @author ThomasL9731
 * @version 1.0
 */

public abstract class Avion {
    Cabine cabine;
    Soute soute;
    String modele;

    public abstract void decoller();

    public boolean ajoutPassager(Passager P) {
        if (soute.peutTransporter(P.getBagage()) && !cabine.estRempli()) {
            cabine.ajoutPassager(P);
            soute.ajouterBagage(P.getBagage());
            return true;
        }
        return false;
    }

    public void enlevePassager(Passager P){
        cabine.enlevePassager(P);
        soute.enleverBagage(P.getBagage());
    }

    /**
 * ajoute des passager dans la soute a partir d'un csv
 * @param  filename pour décrire le chemin d'acces du csv
*/

    public void chargerAvion(String filename) throws IOException {
        BufferedReader in = null;
        ArrayList<String[]> list = new ArrayList<String[]>();
        try {
            in = new BufferedReader(new FileReader(filename));
            String ligne = null;
            while ((ligne = in.readLine()) != null) {
                list.add(ligne.split(","));
            }
            list.forEach(e -> {
                if (!("Age".equals(e[1]))) {
                    Bagage B = new Bagage(Integer.parseInt(e[2]));
                    Passager P = new Passager(e[0], Integer.parseInt(e[1]), B);
                    ajoutPassager(P);
                }
            });
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            in.close();
        }
    }

    public void sauvegarderListeBagages(String filename) throws IOException {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(filename));
            soute.trierBagages();
            out.println("Id,Poids");
            for (Bagage B : soute.getBagages()) {
                out.println(B.getId() + "," + B.getPoids());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }

    public boolean estRempli(){
        return cabine.estRempli();
    }

    public Cabine getCabine() {
        return this.cabine;
    }

    public void setCabine(Cabine cabine) {
        this.cabine = cabine;
    }

    public Soute getSoute() {
        return this.soute;
    }

    public void setSoute(Soute soute) {
        this.soute = soute;
    }

    public String getModele() {
        return this.modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

}
