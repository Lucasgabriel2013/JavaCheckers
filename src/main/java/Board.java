import javax.swing.*;
import java.awt.*;

public class Board extends JFrame {
    PieceColor turn = PieceColor.WHITE;
    BoardButton[][] buttons = new BoardButton[8][8];
    BoardButton clickedPiece = new BoardButton(10, 10);

    Board() {
        super("JavaCheckers 1.0");

        setLayout(new GridLayout(8, 8));
        setSize(800, 800);

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if ((row + col) % 2 == 0) {
                    buttons[row][col] = new BoardButton(row, col);
                    add(buttons[row][col]);
                } else {
                    int finalCol = col;
                    int finalRow = row;
                    buttons[row][col] = new BoardButton(row, col);
                    buttons[row][col].setBackground(Color.BLACK);
                    add(buttons[row][col]);

                    if (row < 3) {
                        buttons[row][col].setPiece(new Piece(PieceColor.BLACK));
                    } else if (row > 4) {
                        buttons[row][col].setPiece(new Piece(PieceColor.WHITE));
                    }
                    buttons[row][col].addActionListener(_ -> pieceClicked(buttons[finalRow][finalCol]));
                }
            }
        }

        setVisible(true);
    }

    public void pieceClicked(BoardButton button) {
        // Brancas
        if (button.hasPiece() && PieceColor.WHITE == turn && button.piece.pieceColor == PieceColor.WHITE) {
            updateBoard();
            clickedPiece = button;

            if (button.row - 1 >= 0 && button.col + 1 < 8) {
                if (!buttons[button.row - 1][button.col + 1].hasPiece()) {
                    buttons[button.row - 1][button.col + 1].setPossibleMove(MoveType.NORMAL);

                } else if (buttons[button.row - 1][button.col + 1].piece.pieceColor == PieceColor.BLACK) {
                    buttons[button.row - 2][button.col + 2].setPossibleMove(MoveType.KILL_RIGHT);
                }
            }

            if (button.row - 1 > 0 && button.col - 1 >= 0) {
                if (!buttons[button.row - 1][button.col - 1].hasPiece()) {
                    buttons[button.row - 1][button.col - 1].setPossibleMove(MoveType.NORMAL);
                } else if (buttons[button.row - 1][button.col - 1].piece.pieceColor == PieceColor.BLACK) {
                    buttons[button.row - 2][button.col - 2].setPossibleMove(MoveType.KILL_LEFT);
                }
            }

        } else if (turn == PieceColor.WHITE && clickedPiece != null && !button.hasPiece()) {
            if (button.moveType == MoveType.NORMAL) {
                button.setPiece(new Piece(PieceColor.WHITE));
                clickedPiece.setPiece(null);
                turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                updateBoard();
            } else if (button.moveType == MoveType.KILL_RIGHT) {
                buttons[button.row + 1][button.col - 1].setPiece(null);
                button.setPiece(new Piece(PieceColor.WHITE));
                clickedPiece.setPiece(null);
                turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                updateBoard();
            } else if (button.moveType == MoveType.KILL_LEFT) {
                buttons[button.row + 1][button.col + 1].setPiece(null);
                button.setPiece(new Piece(PieceColor.WHITE));
                clickedPiece.setPiece(null);
                turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                updateBoard();
            }
        }
        // Pretas
        else if (button.hasPiece() && button.piece.pieceColor == turn && button.piece.pieceColor == PieceColor.BLACK) {
            updateBoard();
            clickedPiece = button;

            if (button.row + 1 < 8 && button.col + 1 < 8) {
                if (!buttons[button.row + 1][button.col + 1].hasPiece()) {
                    buttons[button.row + 1][button.col + 1].setPossibleMove(MoveType.NORMAL);
                } else if (buttons[button.row + 1][button.col + 1].piece.pieceColor == PieceColor.WHITE) {
                    buttons[button.row + 2][button.col + 2].setPossibleMove(MoveType.KILL_RIGHT);
                }
            }

            if (button.row + 1 < 8 && button.col - 1 >= 0) {
                if (!buttons[button.row + 1][button.col - 1].hasPiece()) {
                    buttons[button.row + 1][button.col - 1].setPossibleMove(MoveType.NORMAL);
                } else if (buttons[button.row + 1][button.col - 1].piece.pieceColor == PieceColor.WHITE) {
                    buttons[button.row + 2][button.col - 2].setPossibleMove(MoveType.KILL_LEFT);
                }
            }

        } else if (turn == PieceColor.BLACK && clickedPiece != null && !button.hasPiece()) {
            if (button.moveType == MoveType.NORMAL) {
                button.setPiece(new Piece(PieceColor.BLACK));
                clickedPiece.setPiece(null);
                turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                updateBoard();
            } else if (button.moveType == MoveType.KILL_RIGHT) {
                buttons[button.row - 1][button.col - 1].setPiece(null);
                button.setPiece(new Piece(PieceColor.BLACK));
                clickedPiece.setPiece(null);
                turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                updateBoard();
            } else if (button.moveType == MoveType.KILL_LEFT) {
                buttons[button.row - 1][button.col + 1].setPiece(null);
                button.setPiece(new Piece(PieceColor.BLACK));
                clickedPiece.setPiece(null);
                turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                updateBoard();
            }
        }
    }

    public void updateBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (buttons[row][col].getIcon() == BoardButton.moveIcon || buttons[row][col].getIcon() == BoardButton.killMoveIcon) {
                    buttons[row][col].setIcon(null);
                }
            }
        }
    }
}