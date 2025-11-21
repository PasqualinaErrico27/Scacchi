package chess.util;

import chess.game.GameState;

public class GameSerializer {
    /**
     * Salva la partita come PGN (Portable Game Notation)
     * @param gameState Lo stato del gioco
     * @param whiteName Nome del bianco
     * @param blackName Nome del nero
     * @return Il testo formattato a PGN
     */
    public static String exportToPGN(GameState gameState, String whiteName, String blackName) {
        StringBuilder pgn = new StringBuilder();
        
        // header pgn
        pgn.append("[Event \"Chess Game\"]\n");
        pgn.append("[Site \"Local\"]\n");
        pgn.append("[Date \"").append(java.time.LocalDate.now()).append("\"]\n");
        pgn.append("[White \"").append(whiteName).append("\"]\n");
        pgn.append("[Black \"").append(blackName).append("\"]\n");
        pgn.append("[Result \"").append(getGameResult(gameState)).append("\"]\n\n");
        
        // Mosse
        for (int i = 0; i < gameState.getMoveHistory().size(); i++) {
            if (i % 2 == 0) {
                int moveNumber = (i / 2) + 1;
                pgn.append(moveNumber).append(". ");
            }
            
            String algebraicMove = AlgebraicNotation.moveToAlgebraic(gameState.getMoveHistory().get(i));
            pgn.append(algebraicMove).append(" ");
            
            if (i % 2 == 1) {
                pgn.append("\n");
            }
        }
        
        // Risultato partita
        pgn.append("\n").append(getGameResult(gameState));
        
        return pgn.toString();
    }

    /**
     * Converte la notazione algebrica in un oggetto Move valido
     */
    private static String getGameResult(GameState gameState) {
        if (!gameState.isGameOver()) {
            return "*";
        }
        
        String result = gameState.getGameResult();
        if (result.contains("White wins")) {
            return "1-0";
        } else if (result.contains("Black wins")) {
            return "0-1";
        } else {
            return "1/2-1/2";
        }
    }
}
