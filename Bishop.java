package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.util.List;
import java.util.ArrayList;


public class Bishop extends Piece {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public Bishop(boolean isWhite) {
        super(isWhite);
    }
    
    @Override
    public boolean canMove(Position from, Position to, ChessBoard board) {
        if (!board.isValidPosition(to) || from.equals(to)) {
            return false;
        }
        
        int rowDiff = Math.abs(to.row() - from.row());
        int colDiff = Math.abs(to.col() - from.col());
        
        // Movimento diagonale
        if (rowDiff == colDiff) {
            return isPathClear(from, to, board) && isValidDestination(to, board);
        }
        
        return false;
    }
    
    @Override
    public List<Position> getValidMoves(Position from, ChessBoard board) {
        List<Position> validMoves = new ArrayList<>();

        int[][] directions = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}};
        
        for (int[] direction : directions) {
            int rowStep = direction[0];
            int colStep = direction[1];
            
            for (int distance = 1; distance < ChessBoard.getBoardSize(); distance++) {
                Position to = new Position(
                    from.row() + rowStep * distance,
                    from.col() + colStep * distance
                );
                
                if (!board.isValidPosition(to)) {
                    break;
                }
                
                if (canMove(from, to, board)) {
                    validMoves.add(to);
                    // Controlla se un pezzo blocca
                    if (board.getPiece(to) != null) {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        
        return validMoves;
    }
    
    @Override
    public String getPieceType() {
        return "BISHOP";
    }
    
    @Override
    public String getSymbol() {
        return "B";
    }
    
    @Override
    public Piece copy() {
        Bishop copy = new Bishop(this.isWhite);
        copy.setMoved(this.hasMoved);
        return copy;
    }
}
