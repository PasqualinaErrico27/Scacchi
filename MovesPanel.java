package chess.ui;

import chess.game.GameState;
import chess.game.Move;
import chess.patterns.observer.GameObserver;
import chess.util.AlgebraicNotation;

import javax.swing.*;
import java.awt.*;
import java.util.List;


public class MovesPanel extends JPanel implements GameObserver {
    private JTextArea movesTextArea;
    private JScrollPane scrollPane;
    
    public MovesPanel() {
        initializeComponents();
        setupLayout();
    }
    
    private void initializeComponents() {
        movesTextArea = new JTextArea();
        movesTextArea.setEditable(false);
        movesTextArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        movesTextArea.setBackground(Color.WHITE);
        movesTextArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        scrollPane = new JScrollPane(movesTextArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setPreferredSize(new Dimension(280, 400));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Mosse"));
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     *
     * @param gameState Il nostro observer
     * aggiorna la lista di mosse
     */
    @Override
    public void onGameStateChanged(GameState gameState) {
        updateMovesList(gameState.getMoveHistory());
    }
    
    private void updateMovesList(List<Move> moves) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < moves.size(); i++) {
            Move move = moves.get(i);
            
            if (i % 2 == 0) {
                // White move - start new line with move number
                int moveNumber = (i / 2) + 1;
                sb.append(String.format("%d. ", moveNumber));
            }
            
            // Convert move to algebraic notation
            String algebraicMove = AlgebraicNotation.moveToAlgebraic(move);
            sb.append(algebraicMove);
            
            if (i % 2 == 0) {
                // White move - add space
                sb.append(" ");
            } else {
                // Black move - add newline
                sb.append("\n");
            }
        }
        
        movesTextArea.setText(sb.toString());

        SwingUtilities.invokeLater(() -> movesTextArea.setCaretPosition(movesTextArea.getDocument().getLength()));
    }
}
