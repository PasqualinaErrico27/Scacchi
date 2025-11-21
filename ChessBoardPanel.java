package chess.ui;

import chess.game.*;
import chess.patterns.observer.GameObserver;
import chess.pieces.Piece;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ChessBoardPanel extends JPanel implements GameObserver {
    private static final int BOARD_SIZE = 8;
    private static final int SQUARE_SIZE = 70;
    private static final Color LIGHT_COLOR = new Color(240, 217, 181);
    private static final Color DARK_COLOR = new Color(181, 136, 99);
    private static final Color HIGHLIGHT_COLOR = new Color(255, 255, 0, 128);
    private static final Color SELECTED_COLOR = new Color(0, 255, 0, 128);
    
    private final GameManager gameManager;
    private Position selectedPosition;
    private Position lastMoveFrom;
    private Position lastMoveTo;
    
    public ChessBoardPanel(GameManager gameManager) {
        this.gameManager = gameManager;
        this.selectedPosition = null;
        
        setPreferredSize(new Dimension(SQUARE_SIZE * BOARD_SIZE, SQUARE_SIZE * BOARD_SIZE));
        setBackground(Color.WHITE);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e);
            }
        });
    }
    
    private void handleMouseClick(MouseEvent e) {
        if (gameManager.getGameState().isGameOver()) {
            return;
        }
        
        int col = e.getX() / SQUARE_SIZE;
        int row = e.getY() / SQUARE_SIZE;
        Position clickedPosition = new Position(row, col);
        
        if (selectedPosition == null) {
            // Seleziona un pezzo
            Piece piece = gameManager.getGameState().getBoard().getPiece(clickedPosition);
            if (piece != null && piece.isWhite() == gameManager.getGameState().isWhiteTurn()) {
                selectedPosition = clickedPosition;
                repaint();
            }
        } else {
            // Prova a fare una mossa
            if (selectedPosition.equals(clickedPosition)) {
                // Annulla selezione
                selectedPosition = null;
            } else {
                // Attempt move
                Move move = new Move(selectedPosition, clickedPosition,
                    gameManager.getGameState().getBoard().getPiece(selectedPosition));
                
                if (gameManager.makeMove(move)) {
                    lastMoveFrom = selectedPosition;
                    lastMoveTo = clickedPosition;
                }
                selectedPosition = null;
            }
            repaint();
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawBoard(g2d);
        drawPieces(g2d);
        drawHighlights(g2d);
        
        g2d.dispose();
    }
    
    private void drawBoard(Graphics2D g2d) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Color squareColor = ((row + col) % 2 == 0) ? LIGHT_COLOR : DARK_COLOR;
                g2d.setColor(squareColor);
                g2d.fillRect(col * SQUARE_SIZE, row * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                
                // Draw coordinates
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.PLAIN, 10));
                if (col == 0) {
                    g2d.drawString(String.valueOf(8 - row), 2, row * SQUARE_SIZE + 12);
                }
                if (row == 7) {
                    g2d.drawString(String.valueOf((char)('a' + col)), 
                        col * SQUARE_SIZE + SQUARE_SIZE - 10, BOARD_SIZE * SQUARE_SIZE - 2);
                }
            }
        }
    }
    
    private void drawPieces(Graphics2D g2d) {
        ChessBoard board = gameManager.getGameState().getBoard();
        g2d.setFont(new Font("Serif", Font.BOLD, 40));
        
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Piece piece = board.getPiece(row, col);
                if (piece != null) {
                    String symbol = getPieceSymbol(piece);
                    g2d.setColor(piece.isWhite() ? Color.WHITE : Color.BLACK);
                    

                    FontMetrics fm = g2d.getFontMetrics();
                    int x = col * SQUARE_SIZE + (SQUARE_SIZE - fm.stringWidth(symbol)) / 2;
                    int y = row * SQUARE_SIZE + (SQUARE_SIZE + fm.getAscent()) / 2;

                    g2d.setColor(piece.isWhite() ? Color.BLACK : Color.WHITE);
                    for (int dx = -1; dx <= 1; dx++) {
                        for (int dy = -1; dy <= 1; dy++) {
                            if (dx != 0 || dy != 0) {
                                g2d.drawString(symbol, x + dx, y + dy);
                            }
                        }
                    }

                    g2d.setColor(piece.isWhite() ? Color.WHITE : Color.BLACK);
                    g2d.drawString(symbol, x, y);
                }
            }
        }
    }
    
    private void drawHighlights(Graphics2D g2d) {
        if (selectedPosition != null) {
            g2d.setColor(SELECTED_COLOR);
            g2d.fillRect(selectedPosition.col() * SQUARE_SIZE,
                        selectedPosition.row() * SQUARE_SIZE,
                        SQUARE_SIZE, SQUARE_SIZE);
        }

        if (lastMoveFrom != null && lastMoveTo != null) {
            g2d.setColor(HIGHLIGHT_COLOR);
            g2d.fillRect(lastMoveFrom.col() * SQUARE_SIZE,
                        lastMoveFrom.row() * SQUARE_SIZE,
                        SQUARE_SIZE, SQUARE_SIZE);
            g2d.fillRect(lastMoveTo.col() * SQUARE_SIZE,
                        lastMoveTo.row() * SQUARE_SIZE,
                        SQUARE_SIZE, SQUARE_SIZE);
        }
    }
    
    private String getPieceSymbol(Piece piece) {
        String symbol = switch (piece.getPieceType()) {
            case "KING" -> "♔";
            case "QUEEN" -> "♕";
            case "ROOK" -> "♖";
            case "BISHOP" -> "♗";
            case "KNIGHT" -> "♘";
            case "PAWN" -> "♙";
            default -> "";
        };

        if (!piece.isWhite()) {
            symbol = switch (piece.getPieceType()) {
                case "KING" -> "♚";
                case "QUEEN" -> "♛";
                case "ROOK" -> "♜";
                case "BISHOP" -> "♝";
                case "KNIGHT" -> "♞";
                case "PAWN" -> "♟";
                default -> symbol;
            };
        }
        
        return symbol;
    }
    
    @Override
    public void onGameStateChanged(GameState gameState) {
        // Fai vedere la mossa precedente
        Move lastMove = gameState.getLastMove();
        if (lastMove != null) {
            lastMoveFrom = lastMove.getFrom();
            lastMoveTo = lastMove.getTo();
        } else {
            lastMoveFrom = null;
            lastMoveTo = null;
        }

        selectedPosition = null;
        repaint();
    }
}
