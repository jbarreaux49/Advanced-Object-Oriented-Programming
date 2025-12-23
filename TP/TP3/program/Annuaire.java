package program;
import java.util.ArrayList; // import the ArrayList class

public class Annuaire {

    private ArrayList<Client> clients; 

    public Annuaire() {
        this.clients = new ArrayList<Client>();
    }

	public void ajoutClient(Client C) {
        clients.add(C);
    }

    public void afficheAnnuaire() {
        for (Client client : clients) {
            System.out.println(client.toString());
        }
    }

    public int taille() {
        return clients.size();
    }

    public Client rechercheParId(int id) {
        for (Client client : clients) {
            if (client.getNumeroClient() == id) {
                return client;
            }
        }
        return null;
    }

    public void supprimer(int id) {
        for (Client client : clients) {
            if (client.getNumeroClient() == id) {
                clients.remove(client);
            }
        }
    }

    public void crediter(int id, double somme) {
        for (Client client : clients) {
            if (client.getNumeroClient() == id) {
                client.setSolde(client.getSolde() + somme);
            }
        }
    }

    public double soldeTotal() {
        double x = 0;
        for (Client client : clients) {
            x += client.getSolde();
        }
        return x;
    }

    public boolean contient(Client C) {
        for (Client client : clients) {
            if (client.equals(C)) {
                return true;
            }
        }
        return false;
    }
}
