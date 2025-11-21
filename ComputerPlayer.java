package chess.game;

import chess.patterns.strategy.ComputerStrategy;

public class ComputerPlayer {
    private ComputerStrategy strategy;
    private final boolean isWhite;
    
    public ComputerPlayer(ComputerStrategy strategy, boolean isWhite) {
        this.strategy = strategy;
        this.isWhite = isWhite;
    }
    
    /**
     * Fai una mossa
     */
    public Move makeMove(GameState gameState) {
        return strategy.chooseMove(gameState, isWhite);
    }

    public void setStrategy(ComputerStrategy strategy) {
        this.strategy = strategy;
    }
    
    public boolean isWhite() {
        return isWhite;
    }
}
