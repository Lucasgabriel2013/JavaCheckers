import javax.swing.*;
import java.awt.*;

public class BoardButton extends JButton {
    Piece piece;
    int row, col;
    MoveType moveType = MoveType.NORMAL;

    public static final ImageIcon MOVE_ICON = newIcon("/Move.png", 50, 50);
    public static final ImageIcon KILL_MOVE_ICON = newIcon("/KillMove.png", 50, 50);

    private static final ImageIcon BLACK_QUEEN = newIcon("/BlackQueen.png", 75, 75);
    private static final ImageIcon WHITE_QUEEN = newIcon("/WhiteQueen.png", 75, 75);
    private static final ImageIcon BLACK_PIECE = newIcon("/BlackPiece.png", 75, 75);
    private static final ImageIcon WHITE_PIECE = newIcon("/WhitePiece.png", 75, 75);

    public BoardButton(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Peças
    public void setPiece(Piece piece) {
        if (piece != null) {
            this.piece = piece;
            if (piece.pieceColor == PieceColor.BLACK && piece.isQueen) {
                setIcon(BLACK_QUEEN);
            } else if (piece.pieceColor == PieceColor.WHITE && piece.isQueen) {
                setIcon(WHITE_QUEEN);
            } else if (piece.pieceColor == PieceColor.BLACK) {
                setIcon(BLACK_PIECE);
            } else if (piece.pieceColor == PieceColor.WHITE) {
                setIcon(WHITE_PIECE);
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
                setIcon(MOVE_ICON);
            } else {
                setIcon(KILL_MOVE_ICON);
            }
            moveType = type;
        }
    }

    private static ImageIcon newIcon(String path, int width, int height) {
        Image scaledInstance = new ImageIcon(BoardButton.class.getResource(path))
                .getImage()
                .getScaledInstance(width, height, Image.SCALE_SMOOTH);

        return new ImageIcon(scaledInstance);
    }
}
