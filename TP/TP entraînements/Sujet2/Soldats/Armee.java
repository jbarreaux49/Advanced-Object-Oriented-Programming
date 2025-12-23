package Soldats;

import java.util.ArrayList;
import java.util.List;

import Exceptions.ArmeeVideException;
import Exceptions.TresorerieInsuffisanteException;

public class Armee {
    private ArrayList<Unite> soldats;
    private int tresorerie;
    private int position;

    public Armee(int tresorerie, int position) {
        this.soldats = new ArrayList<Unite>();
        this.tresorerie = tresorerie;
        this.position = position;
    }

    public boolean estDecimee() {
        return this.soldats.size() == 0;
    }

    public boolean peutRecruter(Unite U) {
        return this.tresorerie >= U.getCout();
    }

    public List<Unite> peutRecruter(List<Unite> unites) {
        List<Unite> Recrut = new ArrayList<Unite>();
        for (Unite U : unites) {
            if (this.peutRecruter(U)) {
                Recrut.add(U);
            }
        }
        return Recrut;
    }

    public int taille() {
        return this.soldats.size();
    }

    public void ajouter(Unite U) throws TresorerieInsuffisanteException {
        if (peutRecruter(U)) {
            this.setTresorerie(this.getTresorerie() - U.getCout());
            U.setPosition(this.position);
            this.soldats.add(U);
        } else {
            throw new TresorerieInsuffisanteException();
        }
    }

    public Unite plusProche(Unite U) throws ArmeeVideException {
        if (!this.estDecimee()) {
            Unite stock = soldats.get(0);
            for (Unite unite : soldats) {
                if (Math.abs(U.getPosition() - unite.getPosition()) < Math.abs(U.getPosition() - stock.getPosition())) {
                    System.out.println(U.getPosition() - unite.getPosition());
                    stock = unite;
                }
            }
            return stock;
        } else {
            throw new ArmeeVideException();
        }
    }

    public void combattre(Armee Ennemi) {
        int tour = 1;
        System.out.println("Notre armée");
        for (Unite unite : this.soldats) {
            System.out.println(unite);
        }
        System.out.println("Leur armée");
        for (Unite unite : Ennemi.getSoldats()) {
            System.out.println(unite);
        }
        System.out.println();
        while (!this.estDecimee() && !Ennemi.estDecimee()) {
            try {
                if (tour % 2 != 0) {
                    System.out.println("Tour  : " + tour);
                    tour++;
                    System.out.println("Tour de notre armée");
                    Unite soldat = this.soldats.get(soldats.size() - 1);
                    if (soldat.peutAttaquer(Ennemi.plusProche(soldat))) {
                        soldat.attaquer(Ennemi.plusProche(soldat));
                        if (!Ennemi.plusProche(soldat).estMort()) {
                            if (Ennemi.plusProche(soldat) instanceof Chatman) {
                                Chatman C = (Chatman) Ennemi.plusProche(soldat);
                                System.out.println(soldat.getClass().getSimpleName() + " attaque "
                                        + C.getClass().getSimpleName() + " Il n'a plus que "
                                        + C.getPdv() + " pdv et " + C.getVie() + " vies");
                            } else {
                                System.out.println(soldat.getClass().getSimpleName() + " attaque "
                                        + Ennemi.plusProche(soldat).getClass().getSimpleName() + " Il n'a plus que "
                                        + Ennemi.plusProche(soldat).getPdv() + " pdv");
                            }
                        } else {
                            System.out.println(soldat.getClass().getSimpleName() + " attaque "
                            + Ennemi.plusProche(soldat).getClass().getSimpleName() + " ... " + Ennemi.plusProche(soldat).getClass().getSimpleName() + " est mort");
                            Ennemi.getSoldats().remove(Ennemi.plusProche(soldat));
                        }
                    } else {
                        if (this.getPosition() < Ennemi.getPosition()) {
                            soldat.setPosition(soldat.getPosition() + 1);
                        } else {
                            soldat.setPosition(soldat.getPosition() - 1);
                        }
                        System.out.println(
                                soldat.getClass().getSimpleName() + " avance de 1;  Voila ça nouvelle position : "
                                        + soldat.getPosition());
                    }
                } else {
                    System.out.println("Tour  : " + tour);
                    tour++;
                    System.out.println("Tour de l'enemi");
                    Unite soldat = Ennemi.getSoldats().get(soldats.size() - 1);
                    if (soldat.peutAttaquer(this.plusProche(soldat))) {
                        soldat.attaquer(this.plusProche(soldat));
                        if (!this.plusProche(soldat).estMort()) {
                            if (this.plusProche(soldat) instanceof Chatman) {
                                Chatman C = (Chatman) this.plusProche(soldat);
                                System.out.println(soldat.getClass().getSimpleName() + " attaque "
                                        + C.getClass().getSimpleName() + " Il n'a plus que "
                                        + C.getPdv() + " pdv et " + C.getVie() + " vies");
                            } else {
                                System.out.println(soldat.getClass().getSimpleName() + " attaque "
                                        + this.plusProche(soldat).getClass().getSimpleName() + " Il n'a plus que "
                                        + this.plusProche(soldat).getPdv() + " pdv");
                            }
                        } else {
                            System.out.println(soldat.getClass().getSimpleName() + " attaque "
                            + this.plusProche(soldat).getClass().getSimpleName() + " ... " + this.plusProche(soldat).getClass().getSimpleName() + " est mort");
                            this.getSoldats().remove(this.plusProche(soldat));
                        }
                    } else {
                        if (Ennemi.getPosition() < this.getPosition()) {
                            soldat.setPosition(soldat.getPosition() + 1);
                        } else {
                            soldat.setPosition(soldat.getPosition() - 1);
                        }
                        System.out.println(
                                soldat.getClass().getSimpleName() + " avance de 1;  Voila ça nouvelle position : "
                                        + soldat.getPosition());
                    }
                }
                System.out.println();
            } catch (ArmeeVideException e) {
                System.out.println(e.getMessage());
            }
        }
        if (Ennemi.estDecimee()) {
            System.out.println("On a gagné !");
        } else if (this.estDecimee()) {
            System.out.println("L'ennemi a gagné ... ");
        }
    }

    // GETTERS ANS SETTERS
    public ArrayList<Unite> getSoldats() {
        return this.soldats;
    }

    public void setSoldats(ArrayList<Unite> soldats) {
        this.soldats = soldats;
    }

    public int getTresorerie() {
        return this.tresorerie;
    }

    public void setTresorerie(int tresorerie) {
        this.tresorerie = tresorerie;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

}
