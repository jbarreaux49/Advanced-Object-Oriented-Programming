import java.util.Scanner;
import java.io.IOException;
import java.util.Arrays;
import java.io.FileWriter;
import java.util.Calendar;
import java.util.Date;

public class Calculatrice {

    private Scanner sc;

    public Calculatrice() {
        this.sc = new Scanner(System.in);
    }

    public double saisieNombre() throws Exception {
        System.out.println("Saisi un réel");
        double i = sc.nextDouble();
        sc.nextLine();
        return i;
    }

    public String saisieOperation() throws OperationException {
        String[] valide = { "+", "-", "/", "*" };
        System.out.println("Saisi une opération");
        String i = sc.next();
        if (!Arrays.asList(valide).contains(i)) {
            throw new OperationException("Opération non valide");
        }
        return i;
    }

    public String lancementCalcul() {
        boolean ok;
        double a = 0, b = 0;
        String op = "";
        do {
            try {
                a = this.saisieNombre();
                ok = true;
            } catch (Exception e) {
                ok = false;
                sc.nextLine();
                System.out.println("Erreur de saisi");

            }
        } while (!ok);
        do {
            try {
                op = this.saisieOperation();
                ok = true;
            } catch (OperationException e) {
                ok = false;
                e.printStackTrace();
                System.out.println("Erreur de saisi");
            }
        } while (!ok);
        do {
            try {
                b = this.saisieNombre();
                ok = true;
            } catch (Exception e) {
                ok = false;
                sc.nextLine();
                System.out.println("Erreur de saisi");
            }
        } while (!ok);
        if (op.equals("+")) {
            return a + "+" + b + " = " + (a + b);
        } else if (op.equals("-")) {
            return a + "-" + b + " = " + (a - b);
        } else if (op.equals("/")) {
            try {
                if (b == 0) {
                    throw new ArithmeticException("Interdit de diviser par zero");
                }
                return a + "/" + b + " = " + (a / b);
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }
        } else if (op.equals("*")) {
            return a + "*" + b + " = " + (a * b);
        }
        return "";
    }

    public void ecrireOperation() throws IOException {
        FileWriter w = new FileWriter("log.txt", true);
        Date today = Calendar.getInstance().getTime();
        w.write(this.lancementCalcul() + " " + today + "\r");
        w.close();
    }

}