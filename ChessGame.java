package chess.game;

import chess.patterns.command.*;
import chess.pieces.Piece;

import java.util.List;
import java.util.ArrayList;

public class ChessGame {
    private GameState gameState;
    private final List<Command> commandHistory;
    
    public ChessGame() {
        this.gameState = new GameState();
        this.commandHistory = new ArrayList<>();
    }
    
    /**
     * Prova a fare una mossa
     * @param move La mossa da fare
     * @return vero se riesce a eseguire la mossa
     */
    public boolean makeMove(Move move) {
        if (!isValidMove(move)) {
            return false;
        }
        
        // Esegui il comando
        MoveCommand command = new MoveCommand(gameState, move);
        command.execute();
        commandHistory.add(command);

        checkGameEnd();
        
        return true;
    }

    private boolean isValidMove(Move move) {
        ChessBoard board = gameState.getBoard();
        Piece piece = move.getPiece();

        if (piece == null) return false;
        if (piece.isWhite() != gameState.isWhiteTurn()) return false;
        if (!piece.canMove(move.getFrom(), move.getTo(), board)) return false;

        return !wouldBeInCheck(move);
    }

    private boolean wouldBeInCheck(Move move) {
        // Crea una scacchiera temporanea
        ChessBoard tempBoard = gameState.getBoard().copy();
        tempBoard.makeMove(move);
        
        // Trova il re
        Position kingPos = tempBoard.getKingPosition(move.getPiece().isWhite());
        if (kingPos == null) return true; // Re non trovato

        return tempBoard.isPositionUnderAttack(kingPos, !move.getPiece().isWhite());
    }
    
    /**
     * Controlla finali di gioco
     */
    private void checkGameEnd() {
        boolean isWhiteTurn = gameState.isWhiteTurn();

        Position kingPos = gameState.getBoard().getKingPosition(isWhiteTurn);
        boolean inCheck = gameState.getBoard().isPositionUnderAttack(kingPos, !isWhiteTurn);

        List<Move> validMoves = getAllValidMovesForPlayer(isWhiteTurn);
        
        if (validMoves.isEmpty()) {
            gameState.setGameOver(true);
            if (inCheck) {
                gameState.setGameResult(isWhiteTurn ? "Il nero vince per scacco matto" : "Il bianco vince per scacco matto");
            } else {
                gameState.setGameResult("Patta per stallo");
            }
        } else if (inCheck) {
            gameState.setGameResult(isWhiteTurn ? "Bianco é sotto scacco" : "Nero é sotto scacco");
        } else {
            if (gameState.getGameResult().contains("sotto scacco") && !gameState.getGameResult().contains("matto")) {
                gameState.setGameResult("");
            }
        }
    }
    
    /**
     * Prendi la lista di tutte le mosse valide
     */
    private List<Move> getAllValidMovesForPlayer(boolean isWhite) {
        List<Move> validMoves = new ArrayList<>();
        ChessBoard board = gameState.getBoard();
        
        for (int row = 0; row < ChessBoard.getBoardSize(); row++) {
            for (int col = 0; col < ChessBoard.getBoardSize(); col++) {
                Piece piece = board.getPiece(row, col);
                if (piece != null && piece.isWhite() == isWhite) {
                    Position from = new Position(row, col);
                    List<Position> destinations = piece.getValidMoves(from, board);
                    
                    for (Position to : destinations) {
                        Move move = new Move(from, to, piece);
                        if (isValidMove(move)) {
                            validMoves.add(move);
                        }
                    }
                }
            }
        }
        
        return validMoves;
    }
    
    public GameState getGameState() {
        return gameState;
    }
    
    public void setGameState(GameState gameState) {
        this.gameState = gameState;
        this.commandHistory.clear();
    }
}
