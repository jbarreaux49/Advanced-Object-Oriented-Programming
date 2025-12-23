import java.util.HashSet;

public class entreprise {
    private HashSet<agence> agences;

    public entreprise() {
        this.agences = new HashSet<agence>();
    }

    public HashSet<agence> getAgences() {
        return this.agences;
    }

    public void setAgences(HashSet<agence> agences) {
        this.agences = agences;
    }

    public void ajoutAgence(agence A) {
        this.agences.add(A);
    }

    public int taillePersonnel() {
        int x = 0;
        for (agence agence : agences) {
            x += agence.taillePersonnel();
        }
        return x;
    }

    public int taillePersonnelNonAdministatif() {
        int x = 0;
        for (agence agence : agences) {
            x += agence.taillePersonnelNonAdministatif();
        }
        return x;
    }

    public agence recherche(String nom) {
        for (agence A : agences) {
            if (nom == A.getNom()) {
                return A;
            }
        }
        return null;
    }
}
