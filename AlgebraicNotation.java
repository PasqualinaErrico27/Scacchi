package chess.util;

import chess.game.GameState;
import chess.game.Move;
import chess.pieces.*;


public class AlgebraicNotation {
    
    /**
     * Converte una mossa nella sua forma algebraica
     * @param move La mossa da convertire
     * @return La mossa in forma algebraica
     */
    public static String moveToAlgebraic(Move move) {
        return moveToAlgebraic(move, null);
    }

    private static String moveToAlgebraic(Move move, GameState gameState) {
        if (move == null) {
            return "";
        }
        
        StringBuilder notation = new StringBuilder();
        Piece piece = move.getPiece();
        
        // Arrocco
        if (move.isCastling()) {
            if (move.getTo().col() > move.getFrom().col()) {
                notation.append("O-O"); // Corto
            } else {
                notation.append("O-O-O"); // Lungo
            }
        } else {
            // Simbolo
            String pieceSymbol = piece.getSymbol();
            notation.append(pieceSymbol);
            
            //Se il pezzo é un pedone e cattura prendi colonna di partenza
            if (piece instanceof Pawn && move.isCapture()) {
                char fromFile = (char) ('a' + move.getFrom().col());
                notation.append(fromFile);
            }
            
            // Cattura
            if (move.isCapture()) {
                notation.append("x");
            }
            
            // Destinazione
            notation.append(move.getTo().toAlgebraic());
            
            // Promozione
            if (piece instanceof Pawn && isPromotionMove(move)) {
                notation.append("=Q");
            }
        }
        
        // Simboli di scacco e scacco matto
        if (gameState != null) {
            String result = gameState.getGameResult();
            if (result.contains("checkmate")) {
                notation.append("#");
            } else if (result.contains("check")) {
                notation.append("+");
            }
        }
        
        return notation.toString();
    }
    
    /**
     * Controlla se il pedone é in fase di promozione
     * @param move La mossa attuale
     */
    private static boolean isPromotionMove(Move move) {
        Piece piece = move.getPiece();
        if (!(piece instanceof Pawn)) {
            return false;
        }
        
        int destinationRow = move.getTo().row();
        return (piece.isWhite() && destinationRow == 0) || 
               (!piece.isWhite() && destinationRow == 7);
    }
}
