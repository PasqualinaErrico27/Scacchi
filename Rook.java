package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.util.List;
import java.util.ArrayList;


public class Rook extends Piece {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public Rook(boolean isWhite) {
        super(isWhite);
    }
    
    @Override
    public boolean canMove(Position from, Position to, ChessBoard board) {
        if (!board.isValidPosition(to) || from.equals(to)) {
            return false;
        }
        
        int rowDiff = Math.abs(to.row() - from.row());
        int colDiff = Math.abs(to.col() - from.col());
        
        // Rook moves horizontally or vertically
        if (rowDiff == 0 || colDiff == 0) {
            return isPathClear(from, to, board) && isValidDestination(to, board);
        }
        
        return false;
    }
    
    @Override
    public List<Position> getValidMoves(Position from, ChessBoard board) {
        List<Position> validMoves = new ArrayList<>();
        
        // 4 directions: up, down, left, right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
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
                    // If there's a piece at this position, we can't continue in this direction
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
        return "ROOK";
    }
    
    @Override
    public String getSymbol() {
        return "R";
    }
    
    @Override
    public Piece copy() {
        Rook copy = new Rook(this.isWhite);
        copy.setMoved(this.hasMoved);
        return copy;
    }
}
