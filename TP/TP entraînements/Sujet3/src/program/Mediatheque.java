package src.program;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import src.exceptions.MediathequeException;
import src.util.IODocuments;
import src.util.TriParRef;

/**
 * La classe Mediathque permet de gerer une mediatheque rempli de client et de
 * documents
 * 
 * @author ThomasL9731
 * @version 1.0
 */

public class Mediatheque {
    private Client[] clients;
    private ArrayList<Document> docs;
    private String nom;

    public Mediatheque(String nom) {
        this.clients = new Client[100];
        this.docs = new ArrayList<Document>();
        this.nom = nom;
    }

    public String toString() {
        int count = 0;
        while (clients[count] != null) {
            count++;
        }
        return "Nom : " + this.nom + " nombre de clients " + count + " nombre des documents " + this.docs.size();
    }

    public void ajoutDocument(Document D) {
        this.docs.add(D);
    }

    public void ajoutDocFromFile(String fileName) throws IOException {
        ArrayList<Document> newDocs = IODocuments.lire(fileName);
        for (Document D : newDocs) {
            ajoutDocument(D);
        }
    }

    public void saveConsultable() throws IOException {
        ArrayList<Consultable> C = new ArrayList<Consultable>();
        for (Document D : this.docs) {
            if (D instanceof Consultable) {
                C.add((Consultable) D);
            }
        }
        IODocuments.save(C, "./src/CSV/" + this.getNom() + ".csv");
    }

    public void afficheDocumentSortedByPrice() {
        ArrayList<Document> stock = this.getDocs();
        Collections.sort(stock);
        for (Document document : stock) {
            System.out.println(document.toString());
        }
    }

    public void afficheDocumentSortedByRef() {
        ArrayList<Document> stock = this.getDocs();
        Collections.sort(stock, new TriParRef());
        for (Document document : stock) {
            System.out.println(document.toString());
        }
    }

    public void supprimerDocument(String ref) throws MediathequeException {
        for (Document D : this.docs) {
            if (D.getRef().equals(ref)) {
                this.docs.remove(D);
                return;
            }
        }
        throw new MediathequeException("La ref ne correspond a aucun document de " + this.getNom());
    }

    /**
     * ajout un client et renvoie une exception Mediatheque en cas de probleme
     * 
     * @param C pour décrire un nouveau client a mettre dans la mediathque
     * @return nothing
     */

    public void ajoutClient(Client C) throws MediathequeException {
        for (int i = 0; i < clients.length; i++) {
            if (clients[i] == null) {
                clients[i] = C;
                break;
            } else if (C.getId() == clients[i].getId()) {
                throw new MediathequeException("Id déja présent dans les clients de la médiatheque");
            }
        }
        if (clients[clients.length - 1] != null) {
            throw new MediathequeException("Il y a déja trop de clients dans la médiatheque " + this.nom);
        }
    }

    public void supprimerClient(int id) throws MediathequeException {
        for (int i = 0; i < clients.length; i++) {
            if (clients[i] == null) {
                throw new MediathequeException("Le client n'existe pas dans la médiathèque " + this.getNom());
            } else if (id == clients[i].getId()) {
                Client[] newArr = new Client[100];
                for (int index = 0; index < i; index++) {
                    newArr[index] = clients[index];
                }
                for (int j = i; j < clients.length - 1; j++) {
                    newArr[j] = clients[j + 1];
                }
                clients = newArr;
                break;
            }
        }
    }

    public void afficheClients() {
        for (int i = 0; i < clients.length; i++) {
            if (clients[i] != null) {
                System.out.println(clients[i].toString());
            } else {
                break;
            }
        }
    }

    public Client[] getClients() {
        return this.clients;
    }

    public void setClients(Client[] clients) {
        this.clients = clients;
    }

    public ArrayList<Document> getDocs() {
        return this.docs;
    }

    public void setDocs(ArrayList<Document> docs) {
        this.docs = docs;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

}
