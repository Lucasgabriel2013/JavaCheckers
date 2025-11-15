import javax.swing.*;
import java.awt.*;

public class GameOver extends JPanel {
    JLabel label = new JLabel("GAME OVER", SwingConstants.CENTER);

    GameOver() {
        setBackground(Color.BLACK);
        setLayout(new BorderLayout());
        add(label, BorderLayout.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 30));
    }
}
