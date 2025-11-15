import javax.swing.*;
import java.awt.*;

public class Board extends JPanel {
    Frame frame;

    PieceColor turn = PieceColor.WHITE;
    BoardButton[][] buttons = new BoardButton[8][8];
    BoardButton clickedButton = null;

    Board(Frame frame) {
        this.frame = frame;

        setLayout(new GridLayout(8, 8));
        setSize(1000, 1000);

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
    }

    public void pieceClicked(BoardButton button) {
        // Brancas
        if (button.hasPiece() && PieceColor.WHITE == turn && button.piece.pieceColor == PieceColor.WHITE) {
            updateBoard();
            clickedButton = button;

            setMoves(button, -1);
            if (button.piece.isQueen) {
                setMoves(button, 1);
            }
        }
        // Pretas
        else if (button.hasPiece() && button.piece.pieceColor == turn && button.piece.pieceColor == PieceColor.BLACK) {
            updateBoard();
            clickedButton = button;

            setMoves(button, 1);
            if (button.piece.isQueen) {
                setMoves(button, -1);
            }
        }
        // Movimentar
        else if (clickedButton != null) {
            if (turn == clickedButton.piece.pieceColor && !button.hasPiece()) {
                move(button);
            }
        }
        checkPromotion(button);
    }

    private void move(BoardButton button) {
        boolean isWhite = turn == PieceColor.WHITE;

        if (button.getIcon() == BoardButton.KILL_MOVE_ICON || button.getIcon() == BoardButton.MOVE_ICON) {
            switch (button.moveType) {
                case NORMAL -> {
                    if (!canKill(isWhite)) {
                        button.setPiece(clickedButton.piece);
                        clickedButton.setPiece(null);
                        turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                        updateBoard();
                    }
                }

                case KILL -> {
                    int killedRow = (button.row + clickedButton.row) / 2;
                    int killedCol = (button.col + clickedButton.col) / 2;

                    buttons[killedRow][killedCol].setPiece(null);
                    button.setPiece(clickedButton.piece);
                    clickedButton.setPiece(null);
                    updateBoard();

                    if (canKillFrom(button.row, button.col, isWhite)) {
                        if (button.piece.isQueen) {
                            setMoves(button, 1);
                            setMoves(button, -1);
                        } else if (button.piece.pieceColor == PieceColor.WHITE) {
                            setMoves(button, -1);
                        } else {
                            setMoves(button, 1);
                        }

                        clickedButton = button;
                        return;
                    }

                    turn = (turn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;
                }
            }
        }
    }

    public void updateBoard() {
        boolean black = false;
        boolean white = false;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (buttons[row][col].getIcon() == BoardButton.MOVE_ICON || buttons[row][col].getIcon() == BoardButton.KILL_MOVE_ICON) {
                    buttons[row][col].setIcon(null);
                }

                if (buttons[row][col].piece != null) {
                    if (buttons[row][col].piece.pieceColor == PieceColor.WHITE && !white) {
                        white = true;
                    } else if (buttons[row][col].piece.pieceColor == PieceColor.BLACK && !black) {
                        black = true;
                    }
                }
            }
        }

        if (!black) {
            frame.cardLayout.show(frame.panel, "gameOver");
            frame.gameOver.label.setText("Whites won");
        } else if (!white) {
            frame.cardLayout.show(frame.panel, "gameOver");
            frame.gameOver.label.setText("Blacks won");
        }

        clickedButton = null;
    }

    public void setMoves(BoardButton button, int i) {
        boolean isWhite = button.piece.pieceColor == PieceColor.WHITE;

        // Direita
        if (button.row + i >= 0 && button.row + i < 8 && button.col + 1 >= 0 && button.col + 1 < 8) {
            if (!buttons[button.row + i][button.col + 1].hasPiece()) {
                if (!canKill(isWhite)) {
                    buttons[button.row + i][button.col + 1].setPossibleMove(MoveType.NORMAL);
                }
            } else if (button.row + i * 2 >= 0 && button.row + i * 2 < 8 && button.col + 2 >= 0 && button.col + 2 < 8) {
                if (buttons[button.row + i][button.col + 1].piece.pieceColor != button.piece.pieceColor && !buttons[button.row + i * 2][button.col + 2].hasPiece()) {
                    buttons[button.row + i * 2][button.col + 2].setPossibleMove(MoveType.KILL);
                }
            }
        }

        // Esquerda
        if (button.row + i >= 0 && button.row + i < 8 && button.col - 1 >= 0 && button.col - 1 < 8) {
            if (!buttons[button.row + i][button.col - 1].hasPiece()) {
                if (!canKill(isWhite)) {
                    buttons[button.row + i][button.col - 1].setPossibleMove(MoveType.NORMAL);
                }
            } else if (button.row + i * 2 >= 0 && button.row + i * 2 < 8 && button.col - 2 >= 0 && button.col - 2 < 8) {
                if (buttons[button.row + i][button.col - 1].piece.pieceColor != button.piece.pieceColor && !buttons[button.row + i * 2][button.col - 2].hasPiece()) {
                    buttons[button.row + i * 2][button.col - 2].setPossibleMove(MoveType.KILL);
                }
            }
        }
    }

    public boolean canKill(boolean isWhite) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (buttons[row][col].piece != null &&
                        buttons[row][col].piece.pieceColor == turn) {

                    if (canKillFrom(row, col, isWhite)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean canKillFrom(int row, int col, boolean isWhite) {
        if (!isWhite || buttons[row][col].piece.isQueen) {
            if (row + 2 < 8
                    && col + 2 < 8 && buttons[row + 1][col + 1].hasPiece()
                    && buttons[row + 1][col + 1].piece.pieceColor != turn
                    && !buttons[row + 2][col + 2].hasPiece()
            ) {
                return true;
            }
            return row + 2 < 8
                    && col - 2 >= 0 && buttons[row + 1][col - 1].hasPiece()
                    && buttons[row + 1][col - 1].piece.pieceColor != turn
                    && !buttons[row + 2][col - 2].hasPiece();
        } else {
            if (row - 2 >= 0
                    && col + 2 < 8 && buttons[row - 1][col + 1].hasPiece()
                    && buttons[row - 1][col + 1].piece.pieceColor != turn
                    && !buttons[row - 2][col + 2].hasPiece()
            ) {
                return true;
            }
            return row - 2 >= 0 && col - 2 >= 0
                    && buttons[row - 1][col - 1].hasPiece()
                    && buttons[row - 1][col - 1].piece.pieceColor != turn
                    && !buttons[row - 2][col - 2].hasPiece();
        }
    }

    public void checkPromotion(BoardButton button) {
        if (button.piece == null) return;

        if (button.piece.pieceColor == PieceColor.WHITE && button.row == 0 || button.piece.pieceColor == PieceColor.BLACK && button.row == 7) {
            button.piece.isQueen = true;
            button.setPiece(button.piece);
        }
    }
}