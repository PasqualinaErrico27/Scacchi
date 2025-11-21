package chess.patterns.strategy;

import chess.game.ChessBoard;
import chess.game.GameState;
import chess.game.Move;
import chess.game.Position;
import chess.pieces.*;
import java.util.List;
import java.util.Random;

/**
 * Strategia di attacco per il computer
 * 1. Cattura un pezzo dell’avversario se lo può catturare
 * 2.   Nel 70% dei casi muove il pezzo che permette di avvicinarsi maggiormente al re
 *      Nel 30% dei casi muove il pezzo che permette di avvicinarsi maggiormente alla regina
 */
public class AttackStrategy implements ComputerStrategy {
    private final Random random = new Random();
    
    @Override
    public Move chooseMove(GameState gameState, boolean isWhite) {
        List<Move> validMoves = getAllLegalMoves(gameState, isWhite);
        if (validMoves.isEmpty()) {
            System.out.println("No valid moves found");
            return null;
        }
        
        // Se sotto scacco fai la prima mossa valida
        ChessBoard board = gameState.getBoard();
        if (board.isKingInCheck(isWhite)) {
            return getAllLegalMoves(gameState,isWhite).getFirst();
        }
        
        // 1. Cattura se possibile
        List<Move> captureMoves = validMoves.stream()
            .filter(Move::isCapture)
            .toList();
        
        if (!captureMoves.isEmpty()) {
            return captureMoves.get(random.nextInt(captureMoves.size()));
        }
        
        // 2. Avvicinati al re o alla regina
        Position enemyKingPos = gameState.getBoard().getKingPosition(!isWhite);
        Position enemyQueenPos = findQueenPosition(gameState.getBoard(), !isWhite);
        
        Position targetPos;
        if (random.nextDouble() < 0.7 || enemyQueenPos == null) {
            targetPos = enemyKingPos;
        } else {
            targetPos = enemyQueenPos;
        }
        
        if (targetPos != null) {
            Move bestMove = findMoveCloserToTarget(validMoves, targetPos);
            if (bestMove != null) {
                return bestMove;
            }
        }
        
        // Fallback: random move
        System.out.println(validMoves.get(random.nextInt(validMoves.size())));
        return validMoves.get(random.nextInt(validMoves.size()));
    }
    
    private Position findQueenPosition(ChessBoard board, boolean isWhite) {
        for (int row = 0; row < ChessBoard.getBoardSize(); row++) {
            for (int col = 0; col < ChessBoard.getBoardSize(); col++) {
                Piece piece = board.getPiece(row, col);
                if (piece instanceof Queen && piece.isWhite() == isWhite) {
                    return new Position(row, col);
                }
            }
        }
        return null;
    }
    
    private Move findMoveCloserToTarget(List<Move> moves, Position target) {
        Move bestMove = null;
        double bestDistance = Double.MAX_VALUE;
        
        for (Move move : moves) {
            double distance = calculateDistance(move.getTo(), target);
            if (distance < bestDistance) {
                bestDistance = distance;
                bestMove = move;
            }
        }
        
        return bestMove;
    }
    
    private double calculateDistance(Position from, Position to) {
        int rowDiff = from.row() - to.row();
        int colDiff = from.col() - to.col();
        return Math.sqrt(rowDiff * rowDiff + colDiff * colDiff);
    }
}
