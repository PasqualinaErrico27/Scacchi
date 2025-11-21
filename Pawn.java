package chess.pieces;

import chess.game.ChessBoard;
import chess.game.Position;

import java.io.Serial;
import java.util.List;
import java.util.ArrayList;


public class Pawn extends Piece {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public Pawn(boolean isWhite) {
        super(isWhite);
    }
    
    @Override
    public boolean canMove(Position from, Position to, ChessBoard board) {
        if (!board.isValidPosition(to) || from.equals(to)) {
            return false;
        }
        
        int rowDiff = to.row() - from.row();
        int colDiff = Math.abs(to.col() - from.col());

        int direction = isWhite ? -1 : 1;

        if (colDiff == 0) {
            if (rowDiff == direction && board.getPiece(to) == null) {
                return true;
            }
            if (!hasMoved && rowDiff == 2 * direction && board.getPiece(to) == null) {
                return true;
            }
        }

        if (colDiff == 1 && rowDiff == direction) {
            Piece targetPiece = board.getPiece(to);
            return targetPiece != null && targetPiece.isWhite() != this.isWhite();
        }
        
        return false;
    }
    
    @Override
    public List<Position> getValidMoves(Position from, ChessBoard board) {
        List<Position> validMoves = new ArrayList<>();
        
        int direction = isWhite ? -1 : 1;

        Position oneForward = new Position(from.row() + direction, from.col());
        if (board.isValidPosition(oneForward) && board.getPiece(oneForward) == null) {
            validMoves.add(oneForward);

            if (!hasMoved) {
                Position twoForward = new Position(from.row() + 2 * direction, from.col());
                if (board.isValidPosition(twoForward) && board.getPiece(twoForward) == null) {
                    validMoves.add(twoForward);
                }
            }
        }

        Position leftCapture = new Position(from.row() + direction, from.col() - 1);
        if (canMove(from, leftCapture, board)) {
            validMoves.add(leftCapture);
        }
        
        Position rightCapture = new Position(from.row() + direction, from.col() + 1);
        if (canMove(from, rightCapture, board)) {
            validMoves.add(rightCapture);
        }
        
        return validMoves;
    }
    
    @Override
    public String getPieceType() {
        return "PAWN";
    }
    
    @Override
    public String getSymbol() {
        return "";
    }
    
    @Override
    public Piece copy() {
        Pawn copy = new Pawn(this.isWhite);
        copy.setMoved(this.hasMoved);
        return copy;
    }
}
