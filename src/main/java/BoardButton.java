import javax.swing.*;
import java.awt.*;

public class BoardButton extends JButton {
    Piece piece;
    int row, col;
    MoveType moveType;

    static ImageIcon moveIcon = new ImageIcon(new ImageIcon(BoardButton.class.getResource("/Move.png")).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    static ImageIcon killMoveIcon = new ImageIcon(new ImageIcon(BoardButton.class.getResource("/KillMove.png")).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

    public BoardButton(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Peças
    public void setPiece(Piece piece) {
        if (piece != null) {
            this.piece = piece;
            if (piece.pieceColor == PieceColor.BLACK) {
                ImageIcon icon = new ImageIcon(getClass().getResource("/BlackPiece.png"));
                setIcon(new ImageIcon(icon.getImage().getScaledInstance(75, 75, Image.SCALE_SMOOTH)));
            } else if (piece.pieceColor == PieceColor.WHITE) {
                ImageIcon icon = new ImageIcon(getClass().getResource("/WhitePiece.png"));
                setIcon(new ImageIcon(icon.getImage().getScaledInstance(75, 75, Image.SCALE_SMOOTH)));
            }
        } else {
            setIcon(null);
            this.piece = null;
        }
    }

    public boolean hasPiece() {
        return piece != null;
    }

    // Movimento (Bola amarela / vermelha)
    public void setPossibleMove(MoveType type) {
        if (!hasPiece()) {
            if (type == MoveType.NORMAL) {
                setIcon(moveIcon);
            } else {
                setIcon(killMoveIcon);
            }
            moveType = type;
        }
    }
}
