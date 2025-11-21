package chess.game;

import chess.pieces.Piece;

import java.io.Serial;
import java.io.Serializable;


public class Move implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private final Position from;
    private final Position to;
    private final Piece piece;
    private boolean isCapture;
    private final boolean isCastling;
    
    public Move(Position from, Position to, Piece piece) {
        this.from = from;
        this.to = to;
        this.piece = piece;
        this.isCapture = false;
        this.isCastling = false;
    }
    
    public Position getFrom() {
        return from;
    }
    
    public Position getTo() {
        return to;
    }
    
    public Piece getPiece() {
        return piece;
    }
    
    public void setCapturedPiece(Piece capturedPiece) {
        this.isCapture = capturedPiece != null;
    }
    
    public boolean isCapture() {
        return isCapture;
    }
    
    public boolean isCastling() {
        return isCastling;
    }

    @Override
    public String toString() {
        return from.toAlgebraic() + " -> " + to.toAlgebraic();
    }
}
