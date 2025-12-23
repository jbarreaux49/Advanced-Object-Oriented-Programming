public class Simulation {
    public static void main(String[] args) {
        Equipe E = new Equipe("meteo");
        Equipe E2 = new Equipe("Secu");
        Equipe.setCReb(10000);
        E.start();
        E2.start();
        try {
            while (Equipe.getCReb().getTempsRestant() > 0) {
                System.out.println("Il reste " + Equipe.getCReb().getTempsRestant()/1000 + " secondes");
                Thread.sleep(1000); // sleep for 1 seconds
            }
            System.out.println("Décolaaaaaaaaaaaaage");
        } catch (Exception e) {
            e.getMessage();
        }
        E.interrupt();
        E2.interrupt();
    }
}
