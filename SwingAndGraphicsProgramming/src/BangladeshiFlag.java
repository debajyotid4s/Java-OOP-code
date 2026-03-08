import javax.swing.*;
import java.awt.*;

public class BangladeshiFlag extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.GREEN);
        g.fillRect(0, 0, 300, 180);
        g.setColor(Color.RED);
        g.fillOval(90, 25, 100, 100);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flag");
        BangladeshiFlag BangladeshiFlag = new BangladeshiFlag();

        frame.add(BangladeshiFlag);
        frame.setSize(300, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
