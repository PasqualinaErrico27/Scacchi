package chess.patterns.strategy;

import chess.game.ChessBoard;
import chess.game.GameState;
import chess.game.Move;
import chess.game.Position;
import chess.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public interface ComputerStrategy {
    Move chooseMove(GameState gameState, boolean isWhite);
    
    /**
     * Prende le mosse valide e le mette in una lista
     * @param gameState Lo stato di gioco
     * @param isWhite Il turno di gioco
     * @return La lista di mosse valide
     */

    default List<Move> getAllLegalMoves(GameState gameState, boolean isWhite) {
        List<Move> legalMoves = new ArrayList<>();
        ChessBoard board = gameState.getBoard();

        for (int row = 0; row < ChessBoard.getBoardSize(); row++) {
            for (int col = 0; col < ChessBoard.getBoardSize(); col++) {
                Piece piece = board.getPiece(row, col);
                if (piece != null && piece.isWhite() == isWhite) {
                    Position from = new Position(row, col);
                    List<Position> destinations = piece.getValidMoves(from, board);

                    for (Position to : destinations) {
                        Move move = new Move(from, to, piece);
                        Piece capturedPiece = board.getPiece(to);
                        if (capturedPiece != null) {
                            move.setCapturedPiece(capturedPiece);
                        }

                        GameState clonedState = gameState.cloneGameState();
                        clonedState.getBoard().makeMove(move);

                        if (!clonedState.getBoard().isKingInCheck(isWhite)) {
                            legalMoves.add(move);
                        }
                    }
                }
            }
        }

        return legalMoves;
    }
}
