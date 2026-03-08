import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple GUI Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200); // Set frame size
        JLabel label = new JLabel("Press the button!");
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JButton button = new JButton("Click Me!");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Button was clicked!");
            }
        });

        frame.getContentPane().add(label, "North");
        frame.getContentPane().add(button, "South");

        frame.setVisible(true);
    }
}
