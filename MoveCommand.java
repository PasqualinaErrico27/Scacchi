package chess.patterns.command;

import chess.game.GameState;
import chess.game.Move;
import chess.pieces.Piece;

public class MoveCommand implements Command {
    private final GameState gameState;
    private final Move move;
    private final Piece capturedPiece;

    public MoveCommand(GameState gameState, Move move) {
        this.gameState = gameState;
        this.move = move;
        this.capturedPiece = gameState.getBoard().getPiece(move.getTo());
    }
    
    @Override
    public void execute() {
        // Imposta il pezzo selezionato
        if (capturedPiece != null) {
            move.setCapturedPiece(capturedPiece);
        }
        
        // Fai la mossa e cambia turno
        gameState.getBoard().makeMove(move);
        gameState.addMove(move);
        gameState.switchTurn();
    }

    
    public Move getMove() {
        return move;
    }
}
