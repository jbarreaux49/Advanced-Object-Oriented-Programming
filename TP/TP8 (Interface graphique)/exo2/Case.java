import javax.swing.*;
import java.awt.event.*;

import javax.swing.border.Border;
import java.awt.*;

public class Case {
    private int x;
    private int y;
    private JLabel l;

    public Case(JFrame F, int x, int y, Game G) {
        Border border = BorderFactory.createLineBorder(Color.BLACK, 1);
        l = new JLabel();
        l.setBorder(border);
        l.setFont(new Font("Serif", Font.PLAIN, 40));
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setVerticalAlignment(SwingConstants.CENTER);
        l.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String signe = "";
                if (G.gagne()) {
                    F.getContentPane().removeAll();
                    JFrame F2 = new JFrame();
                    F2.setSize(600, 600);
                    F2.setTitle("Message de fin");
                    JLabel win = new JLabel("Le gagnant est " + G.getWinner());
                    win.setHorizontalAlignment(SwingConstants.CENTER);
                    win.setVerticalAlignment(SwingConstants.CENTER);
                    F2.add(win);
                    F2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    F2.setVisible(true);
                } else {
                    if (G.getTour() == 1 && l.getText().equals("")) {
                        signe = "x";
                    } else if ((G.getTour() == 2 && l.getText().equals(""))) {
                        signe = "o";
                    }
                }
                if (l.getText().equals("")) {
                    l.setText(signe);
                    G.jouer(x, y);
                }

            }
        });
        F.add(l);
    }

    public int getX() {
        return this.x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public JLabel getL() {
        return this.l;
    }

    public void setL(JLabel l) {
        this.l = l;
    }

}
