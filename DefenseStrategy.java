package chess.patterns.strategy;

import chess.game.ChessBoard;
import chess.game.GameState;
import chess.game.Move;
import chess.game.Position;

import java.util.List;
import java.util.Random;

/**
 * Strategia di difesa per il computer
 * 1. Cattura un pezzo dell’avversario se lo può catturare
 * 2.   Nel 70% dei casi muove un pezzo che non può essere catturato dopo lo spostamento
 *      Nel 30% dei casi muove casualmente uno dei pezzi
 */
public class DefenseStrategy implements ComputerStrategy {
    private final Random random = new Random();
    
    @Override
    public Move chooseMove(GameState gameState, boolean isWhite) {
        List<Move> validMoves = getAllLegalMoves(gameState, isWhite);
        if (validMoves.isEmpty()) {
            return null;
        }
        
        // Se il re é sotto scacco trova la prima mossa valida
        ChessBoard board = gameState.getBoard();
        Position kingPos = board.getKingPosition(isWhite);
        if (kingPos != null && board.isPositionUnderAttack(kingPos, !isWhite)) {
            return validMoves.getFirst();
        }
        
        // 1. Cattura come prima cosa
        List<Move> captureMoves = validMoves.stream()
            .filter(Move::isCapture)
            .toList();
        
        if (!captureMoves.isEmpty()) {
            return captureMoves.get(random.nextInt(captureMoves.size()));
        }
        
        // 2. Se non trova catture controlla il random e fa azione corrispondente
        if (random.nextDouble() < 0.7) {
            Move safeMove = findSafeMove(gameState, validMoves, isWhite);
            if (safeMove != null) {
                return safeMove;
            }
        }
        
        // Se qualcosa va storto restituisci una mossa a caso
        return validMoves.get(random.nextInt(validMoves.size()));
    }

    /**
     * Trova una mossa che rispetti la prima condizione del secondo punto
     * @param gameState Lo stato di gioco
     * @param moves Le liste di mosse validi
     * @param isWhite Turno corrente
     * @return La mossa scelta
     */
    private Move findSafeMove(GameState gameState, List<Move> moves, boolean isWhite) {
        List<Move> safeMoves = new java.util.ArrayList<>();
        
        for (Move move : moves) {
            if (isSafeMove(gameState, move, isWhite)) {
                safeMoves.add(move);
            }
        }
        
        if (safeMoves.isEmpty()) {
            return null;
        }
        
        return safeMoves.get(random.nextInt(safeMoves.size()));
    }

    /**
     * Simula la mossa sicura
     */
    private boolean isSafeMove(GameState gameState, Move move, boolean isWhite) {
        //Fai una copia completa della scacchiera
        ChessBoard tempBoard = gameState.getBoard().copy();
        
        // Fai mossa nella scacchiera temporanea
        tempBoard.makeMove(move);

        return !tempBoard.isPositionUnderAttack(move.getTo(), !isWhite);
    }
}
