import javax.swing.*;
import java.awt.*;

/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setLayout(new GridLayout(3, 3));
        Game G = new Game();
        frame.add(new Case(frame, 0, 0, G).getL());
        frame.add(new Case(frame, 0, 1, G).getL());
        frame.add(new Case(frame, 0, 2, G).getL());
        frame.add(new Case(frame, 1, 0, G).getL());
        frame.add(new Case(frame, 1, 1, G).getL());
        frame.add(new Case(frame, 1, 2, G).getL());
        frame.add(new Case(frame, 2, 0, G).getL());
        frame.add(new Case(frame, 2, 1, G).getL());
        frame.add(new Case(frame, 2, 2, G).getL());
        frame.setSize(600, 600);
        frame.setTitle("exercice 1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
    }
}