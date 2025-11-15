import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {
    Board board = new Board(this);
    GameOver gameOver = new GameOver();

    CardLayout cardLayout = new CardLayout();
    JPanel panel = new JPanel(cardLayout);

    Frame() {
        setTitle("Checkers");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        setSize(800, 800);
        add(panel, BorderLayout.CENTER);

        panel.add(board, "board");
        panel.add(gameOver, "gameOver");

        cardLayout.show(panel, "board");

        setVisible(true);
    }
}

