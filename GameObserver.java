package chess.patterns.observer;

import chess.game.GameState;

public interface GameObserver {
    /**
     * Viene chiamato quando lo stato di gioco cambia
     */
    void onGameStateChanged(GameState gameState);
}
