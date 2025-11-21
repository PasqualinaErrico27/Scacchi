package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.util.List;
import java.util.ArrayList;


public class Queen extends Piece {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public Queen(boolean isWhite) {
        super(isWhite);
    }
    
    @Override
    public boolean canMove(Position from, Position to, ChessBoard board) {
        if (!board.isValidPosition(to) || from.equals(to)) {
            return false;
        }
        
        int rowDiff = Math.abs(to.row() - from.row());
        int colDiff = Math.abs(to.col() - from.col());
        
        // Queen moves like rook (horizontal/vertical) or bishop (diagonal)
        boolean isHorizontalVertical = (rowDiff == 0 || colDiff == 0);
        boolean isDiagonal = (rowDiff == colDiff);
        
        if (isHorizontalVertical || isDiagonal) {
            return isPathClear(from, to, board) && isValidDestination(to, board);
        }
        
        return false;
    }
    
    @Override
    public List<Position> getValidMoves(Position from, ChessBoard board) {
        List<Position> validMoves = new ArrayList<>();
        
        // All 8 directions: horizontal, vertical, and diagonal
        int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1},  // Horizontal and vertical
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1}  // Diagonal
        };
        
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
        return "QUEEN";
    }
    
    @Override
    public String getSymbol() {
        return "Q";
    }
    
    @Override
    public Piece copy() {
        Queen copy = new Queen(this.isWhite);
        copy.setMoved(this.hasMoved);
        return copy;
    }
}
