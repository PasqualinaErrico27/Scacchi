package chess.game;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;


public class GameState implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private ChessBoard board;
    private boolean isWhiteTurn;
    private List<Move> moveHistory;
    private boolean gameOver;
    private String gameResult;
    private Position enPassantTarget;
    private boolean whiteCanCastleKingSide;
    private boolean whiteCanCastleQueenSide;
    private boolean blackCanCastleKingSide;
    private boolean blackCanCastleQueenSide;
    
    public GameState() {
        this.board = new ChessBoard();
        this.isWhiteTurn = true;
        this.moveHistory = new ArrayList<>();
        this.gameOver = false;
        this.gameResult = "";
        this.enPassantTarget = null;
        this.whiteCanCastleKingSide = true;
        this.whiteCanCastleQueenSide = true;
        this.blackCanCastleKingSide = true;
        this.blackCanCastleQueenSide = true;
    }
    
    public ChessBoard getBoard() {
        return board;
    }
    
    public void setBoard(ChessBoard board) {
        this.board = board;
    }
    
    public boolean isWhiteTurn() {
        return isWhiteTurn;
    }
    
    public void setWhiteTurn(boolean whiteTurn) {
        this.isWhiteTurn = whiteTurn;
    }
    
    public List<Move> getMoveHistory() {
        return moveHistory;
    }
    
    public void addMove(Move move) {
        moveHistory.add(move);
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    
    public String getGameResult() {
        return gameResult;
    }
    
    public void setGameResult(String gameResult) {
        this.gameResult = gameResult;
    }
    
    public void setEnPassantTarget(Position enPassantTarget) {
        this.enPassantTarget = enPassantTarget;
    }

    @Deprecated
    public boolean canCastle(boolean isWhite, boolean kingSide) {
        if (isWhite) {
            return kingSide ? whiteCanCastleKingSide : whiteCanCastleQueenSide;
        } else {
            return kingSide ? blackCanCastleKingSide : blackCanCastleQueenSide;
        }
    }
    public void switchTurn() {
        isWhiteTurn = !isWhiteTurn;
    }

    public Move getLastMove() {
        if (moveHistory.isEmpty()) {
            return null;
        }
        return moveHistory.getLast();
    }

    /**
     * Copia lo stato del gioco
     */

    public GameState cloneGameState() {
        GameState clone = new GameState();

        // Copia scacchiera
        clone.setBoard(this.board.copy());

        // Copia informazioni di turno
        clone.setWhiteTurn(this.isWhiteTurn);

        // Copia cronologia mosse
        clone.moveHistory = new ArrayList<>(this.moveHistory);

        // Copia stato di gioco
        clone.setGameOver(this.gameOver);
        clone.setGameResult(this.gameResult);

        // Copia en passant
        if (this.enPassantTarget != null) {
            clone.setEnPassantTarget(new Position(this.enPassantTarget.row(), this.enPassantTarget.col()));
        }

        // Copia diritti arrocco
        clone.whiteCanCastleKingSide = this.whiteCanCastleKingSide;
        clone.whiteCanCastleQueenSide = this.whiteCanCastleQueenSide;
        clone.blackCanCastleKingSide = this.blackCanCastleKingSide;
        clone.blackCanCastleQueenSide = this.blackCanCastleQueenSide;

        return clone;
    }
}
