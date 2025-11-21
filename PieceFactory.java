package chess.patterns.factory;

import chess.pieces.Piece;
import chess.pieces.*;

public class PieceFactory {
    
    /**
     * Crea il pezzo desiderato
     * @param pieceType Il tipo di pezzo
     * @param isWhite Il colore del pezzo
     * @return Il pezzo creato
     * @throws IllegalArgumentException se il pezzo non é valido
     */
    public static Piece createPiece(String pieceType, boolean isWhite) {
        return switch (pieceType.toUpperCase()) {
            case "KING" -> new King(isWhite);
            case "QUEEN" -> new Queen(isWhite);
            case "ROOK" -> new Rook(isWhite);
            case "BISHOP" -> new Bishop(isWhite);
            case "KNIGHT" -> new Knight(isWhite);
            case "PAWN" -> new Pawn(isWhite);
            default -> throw new IllegalArgumentException("Invalid piece type: " + pieceType);
        };
    }
}
