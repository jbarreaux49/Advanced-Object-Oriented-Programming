public class Main {
    public static void main(String[] args) { 
        int rep = Saisie.lireEntier("Que voulez vous faire ? (1,2,3,4)");
        try {
            if (rep == 1) {
                Compte C = new Compte(0, 0);
                C.deposer(-10);
            }else if (rep == 2) {
                Compte C = new Compte(0, 0);
                C.retirer(-10);
            }else if (rep == 3) {
                CompteEpargne C = new CompteEpargne(0, 0, 0);
                C.deposer(-10);
            }else{
                CompteEpargne C = new CompteEpargne(0, 0, 0);
                C.retirer(-10);
            }
        } catch (CompteException e) {
            e.getErrorBanque();
        }
    }
}
