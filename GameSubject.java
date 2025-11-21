package chess.patterns.observer;

import chess.game.GameState;
import java.util.List;
import java.util.ArrayList;

public class GameSubject {
    private final List<GameObserver> observers;
    private GameState gameState;
    
    public GameSubject() {
        this.observers = new ArrayList<>();
    }
    
    public void addObserver(GameObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }
    
    public void setGameState(GameState gameState) {
        this.gameState = gameState;
        notifyObservers();
    }
    
    public GameState getGameState() {
        return gameState;
    }
    
    protected void notifyObservers() {
        for (GameObserver observer : observers) {
            observer.onGameStateChanged(gameState);
        }
    }
}
