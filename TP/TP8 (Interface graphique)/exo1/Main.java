import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        JButton B = new JButton("OK");
        JLabel L = new JLabel();
        JTextField input = new JTextField(40);
        L.setText("What is your name?");
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        B.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println(input.getText());
            }
        });
        panel.add(L);
        panel.add(input);
        panel.add(B);
        frame.add(panel);
        frame.setSize(400, 300);
        frame.setTitle("exercice 1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
