package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


public abstract class Piece implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    protected boolean isWhite;
    protected boolean hasMoved;
    
    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
        this.hasMoved = false;
    }
    
    public boolean isWhite() {
        return isWhite;
    }
    
    public void setMoved(boolean moved) {
        this.hasMoved = moved;
    }
    
    /**
     * Controlla la validita della mossa
     */
    public abstract boolean canMove(Position from, Position to, ChessBoard board);
    
    /**
     * Prendi tutte le mosse possibili
     */
    public abstract List<Position> getValidMoves(Position from, ChessBoard board);

    public abstract String getPieceType();

    public abstract String getSymbol();

    public abstract Piece copy();
    
    /**
     * Helper method to check if a path is clear between two positions
     */
    protected boolean isPathClear(Position from, Position to, ChessBoard board) {
        int rowDiff = to.row() - from.row();
        int colDiff = to.col() - from.col();
        
        int rowStep = Integer.compare(rowDiff, 0);
        int colStep = Integer.compare(colDiff, 0);
        
        int currentRow = from.row() + rowStep;
        int currentCol = from.col() + colStep;
        
        while (currentRow != to.row() || currentCol != to.col()) {
            if (board.getPiece(currentRow, currentCol) != null) {
                return false;
            }
            currentRow += rowStep;
            currentCol += colStep;
        }
        
        return true;
    }
    
    /**
     * Check if the destination has an enemy piece or is empty
     */
    protected boolean isValidDestination(Position to, ChessBoard board) {
        Piece destinationPiece = board.getPiece(to);
        return destinationPiece == null || destinationPiece.isWhite() != this.isWhite();
    }
}
