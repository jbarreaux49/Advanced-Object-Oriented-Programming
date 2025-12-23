import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            File myObj = new File("./filename.txt");
            if (myObj.exists()) {
                if (myObj.isFile()) {
                    System.out.println("Chemin : " + myObj.getPath());
                    System.out.println("Type : fichier");
                    System.out.println("Taille du fichier : " + myObj.length() + " octets");
                    System.out.println("Chemin absolu : " + myObj.getAbsolutePath());
                }else if (myObj.isDirectory()) {
                    System.out.println("Chemin : " + myObj.getPath());
                    System.out.println("Type : répertoire");
                    System.out.println("liste des fichiers et dossier du répertoire : " + myObj.getPath() + " : ");
                    for (String e : myObj.list()) {
                        System.out.println(e);
                    }
                }
            } else {
                System.out.println("le chemin n'existe pas");

            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}