package chess.game;

import chess.patterns.observer.GameSubject;
import chess.patterns.strategy.*;

import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class GameManager extends GameSubject {
    private ChessGame chessGame;
    private final ComputerPlayer cpPlayer;
    private final boolean cpEnabled;
    private final Timer aiMoveTimer;
    private String whiteName;
    private String blackName;
    
    public GameManager(boolean AIEnabled) {
        this.chessGame = new ChessGame();
        this.cpEnabled = AIEnabled;
        // Timer per le mosse del computer
        this.aiMoveTimer = new Timer(1000, _ -> makeComputerMove());
        this.aiMoveTimer.setRepeats(false);
        if (AIEnabled) {
            this.cpPlayer = new ComputerPlayer(new AttackStrategy(), false);
        }
        else {
            this.cpPlayer = null;
            aiMoveTimer.stop();
        }
        this.whiteName = "White";
        this.blackName = "Black";

        setGameState(chessGame.getGameState());
    }
    
    /**
     * @param move la mossa selezionata
     * @return fai la mossa se valida
     */
    public boolean makeMove(Move move) {

        if (chessGame.getGameState().isGameOver()) {
            return false;
        }

        System.out.println(cpEnabled);
        //Se il computer é abilitato e il turno non é del giocatore non fa valere le mosse
        if (!chessGame.getGameState().isWhiteTurn() && cpEnabled) {
            return false;
        }
        
        boolean moveSuccessful = chessGame.makeMove(move);
        if (moveSuccessful) {
            setGameState(chessGame.getGameState());
            
            // Fai fare la mossa al computer se abilitato
            if (!chessGame.getGameState().isWhiteTurn() && 
                !chessGame.getGameState().isGameOver() &&
                    cpEnabled) {

                aiMoveTimer.start();
            }
        }
        
        return moveSuccessful;
    }
    
    /**
     * Mossa computer
     */
    private void makeComputerMove() {
        if (chessGame.getGameState().isGameOver() || 
            chessGame.getGameState().isWhiteTurn()) {
            return;
        }
        
        Move cpMove = cpPlayer.makeMove(chessGame.getGameState());
        if (cpMove != null) {
            boolean moveSuccessful = chessGame.makeMove(cpMove);
            if (moveSuccessful) {
                SwingUtilities.invokeLater(() -> setGameState(chessGame.getGameState()));
            }
        }
    }
    
    /**
     * Start a new game
     */
    public void startNewGame() {
        aiMoveTimer.stop();
        chessGame = new ChessGame();
        setGameState(chessGame.getGameState());
    }
    
    /**
     * Set the AI strategy
     */
    public void setAIStrategy(ComputerStrategy strategy, boolean isEnabled) {
        if (isEnabled)
            cpPlayer.setStrategy(strategy);
    }
    
    /**
     * Imposta nomi dei giocatori
     */
    public void setPlayerNames(String whiteName, String blackName) {
        this.whiteName = whiteName != null ? whiteName : "White";
        this.blackName = blackName != null ? blackName : "Black";
    }

    // Restituisci nomi
    public String getWhiteName() {
        return whiteName;
    }
    
    public String getBlackName() {
        return blackName;
    }

}
