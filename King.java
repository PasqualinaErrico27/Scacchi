package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.util.List;
import java.util.ArrayList;


public class King extends Piece {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public King(boolean isWhite) {
        super(isWhite);
    }
    
    @Override
    public boolean canMove(Position from, Position to, ChessBoard board) {
        if (!board.isValidPosition(to) || from.equals(to)) {
            return false;
        }
        
        int rowDiff = Math.abs(to.row() - from.row());
        int colDiff = Math.abs(to.col() - from.col());
        
        // Muove in una sola direzione
        if (rowDiff <= 1 && colDiff <= 1) {
            return isValidDestination(to, board);
        }
        
        return false;
    }
    
    @Override
    public List<Position> getValidMoves(Position from, ChessBoard board) {
        List<Position> validMoves = new ArrayList<>();

        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {
                if (rowOffset == 0 && colOffset == 0) continue;
                
                Position to = new Position(from.row() + rowOffset, from.col() + colOffset);
                if (canMove(from, to, board)) {
                    validMoves.add(to);
                }
            }
        }
        
        return validMoves;
    }
    
    @Override
    public String getPieceType() {
        return "KING";
    }
    
    @Override
    public String getSymbol() {
        return "K";
    }
    
    @Override
    public Piece copy() {
        King copy = new King(this.isWhite);
        copy.setMoved(this.hasMoved);
        return copy;
    }
}
