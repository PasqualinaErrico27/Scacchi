package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.util.List;
import java.util.ArrayList;


public class Knight extends Piece {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public Knight(boolean isWhite) {
        super(isWhite);
    }
    
    @Override
    public boolean canMove(Position from, Position to, ChessBoard board) {
        if (!board.isValidPosition(to) || from.equals(to)) {
            return false;
        }
        
        int rowDiff = Math.abs(to.row() - from.row());
        int colDiff = Math.abs(to.col() - from.col());
        
        // Si muove di 2 in una direzione e 1 nell altra o viceversa
        boolean isValidKnightMove = (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2);
        
        if (isValidKnightMove) {
            return isValidDestination(to, board);
        }
        
        return false;
    }
    
    @Override
    public List<Position> getValidMoves(Position from, ChessBoard board) {
        List<Position> validMoves = new ArrayList<>();

        int[][] knightMoves = {
            {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
            {1, -2}, {1, 2}, {2, -1}, {2, 1}
        };
        
        for (int[] move : knightMoves) {
            Position to = new Position(from.row() + move[0], from.col() + move[1]);
            if (canMove(from, to, board)) {
                validMoves.add(to);
            }
        }
        
        return validMoves;
    }
    
    @Override
    public String getPieceType() {
        return "KNIGHT";
    }
    
    @Override
    public String getSymbol() {
        return "N";
    }
    
    @Override
    public Piece copy() {
        Knight copy = new Knight(this.isWhite);
        copy.setMoved(this.hasMoved);
        return copy;
    }
}
