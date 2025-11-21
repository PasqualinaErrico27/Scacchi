package chess.ui;

import chess.game.GameManager;
import chess.game.GameState;
import chess.patterns.strategy.AttackStrategy;
import chess.patterns.strategy.DefenseStrategy;
import chess.util.GameSerializer;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

import static java.lang.System.exit;


public class ChessFrame extends JFrame {
    private final GameManager gameManager;
    private ChessBoardPanel boardPanel;
    private MovesPanel movesPanel;
    private JComboBox<String> strategyComboBox;
    private JLabel statusLabel;
    private JLabel p1name;
    private JLabel p2name;
    private JPanel UI;
    
    public ChessFrame(GameManager gameManager, boolean aiEnabled) {
        this.gameManager = gameManager;
        initializeComponents(aiEnabled);
        setupLayout();
        try {
            setIconImage(ImageIO.read(new File("out/king.png")));
        }
        catch (IOException e) {
            exit(1);
        }
        setupFrame();
    }
    
    private void initializeComponents(boolean aiEnabled) {
        UI = new JPanel();
        boardPanel = new ChessBoardPanel(gameManager);
        movesPanel = new MovesPanel();
        
        // Observer per le mosse
        gameManager.addObserver(movesPanel);
        gameManager.addObserver(boardPanel);
        gameManager.addObserver(this::updateStatusLabel);
        
        // Selezione strategia
        if(aiEnabled) {
            strategyComboBox = new JComboBox<>(new String[]{"Attacco", "Difesa"});
        }
        else
            strategyComboBox = new JComboBox<>(new String[]{"Non abilitato"});
        strategyComboBox.addActionListener(_ -> updateAIStrategy(aiEnabled));
        
        // Informazioni di gioco
        statusLabel = new JLabel("Muove il bianco");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        p2name = new JLabel(gameManager.getWhiteName());
        p1name = new JLabel(gameManager.getBlackName());
        p1name.setFont(new Font("Arial", Font.BOLD, 14));
        p1name.setHorizontalAlignment(SwingConstants.CENTER);
        p2name.setFont(new Font("Arial", Font.BOLD, 14));
        p2name.setHorizontalAlignment(SwingConstants.CENTER);

        strategyComboBox.setSelectedItem("Attacco");
        updateAIStrategy(aiEnabled);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());


// Pannello a sinistra con i nomi dei giocatori
        JPanel namesPanel = new JPanel();
        namesPanel.setLayout(new BoxLayout(namesPanel, BoxLayout.Y_AXIS));

// Primo pannello con nome del giocatore 1
        JPanel p1Panel = new JPanel(new BorderLayout());
        p1Panel.setPreferredSize(new Dimension(100, 100)); // dimensione fissa opzionale
        p1Panel.add(p1name, BorderLayout.CENTER);

// Spazio tra i due pannelli
        namesPanel.add(p1Panel);
        namesPanel.add(Box.createVerticalStrut(20)); // spazio verticale

// Secondo pannello con nome del giocatore 2 (in basso)
        JPanel p2Panel = new JPanel(new BorderLayout());
        p2Panel.setPreferredSize(new Dimension(100, 100)); // dimensione fissa opzionale
        p2Panel.add(p2name, BorderLayout.CENTER);

        namesPanel.add(p2Panel);

// Aggiungi il pannello a sinistra dell'interfaccia principale
        UI.add(namesPanel, BorderLayout.WEST);

// Pannello centrale con la scritta "Muove il bianco" sopra la scacchiera
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(statusLabel, BorderLayout.NORTH);  // "Muove il bianco"
        centerPanel.add(boardPanel, BorderLayout.CENTER);  // Scacchiera
        UI.add(centerPanel, BorderLayout.CENTER);

// Pannello a destra con strategia, mosse e bottoni
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(300, 600));

// Strategia
        JPanel strategyPanel = new JPanel(new FlowLayout());
        strategyPanel.add(new JLabel("Strategia Computer:"));
        strategyPanel.add(strategyComboBox);
        rightPanel.add(strategyPanel, BorderLayout.NORTH);

// Mosse
        rightPanel.add(movesPanel, BorderLayout.CENTER);

// Pulsanti
        JPanel buttonPanel = getPanel();
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        UI.add(rightPanel, BorderLayout.EAST);

// Aggiungi tutto al frame
        this.add(UI, BorderLayout.CENTER);

    }

    private JPanel getPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5));

        JButton newGameButton = new JButton("Nuova Partita");
        newGameButton.addActionListener(_ -> gameManager.startNewGame());

        JButton saveButton = new JButton("Salva Partita");
        saveButton.addActionListener(_ -> savePGN());

        buttonPanel.add(newGameButton);
        buttonPanel.add(saveButton);
        return buttonPanel;
    }

    
    private void setupFrame() {
        setTitle("Scacchi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }
    
    private void updateAIStrategy(boolean isEnabled) {
        String selectedStrategy = (String) strategyComboBox.getSelectedItem();
        if ("Attacco".equals(selectedStrategy)) {
            gameManager.setAIStrategy(new AttackStrategy(),isEnabled);
        } else if ("Difesa".equals(selectedStrategy)) {
            gameManager.setAIStrategy(new DefenseStrategy(),isEnabled);
        }
    }
    
    private void savePGN() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "File PGN", "pgn"));
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String filename = file.getAbsolutePath();
            if (!filename.endsWith(".pgn")) {
                filename += ".pgn";
            }
            
            try {
                String pgnContent = GameSerializer.exportToPGN(
                    gameManager.getGameState(), 
                    gameManager.getWhiteName(), 
                    gameManager.getBlackName()
                );
                java.nio.file.Files.write(java.nio.file.Paths.get(filename), pgnContent.getBytes());
                JOptionPane.showMessageDialog(this, "Partita salvata come PGN nel percorso selezionato",
                    "Salva", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Errore nel salvataggio: " + ex.getMessage(),
                    "Errore", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Update the status label with current game information
     */
    private void updateStatusLabel(GameState gameState) {
        StringBuilder status = new StringBuilder();
        
        if (gameState.isGameOver()) {
            status.append(gameState.getGameResult());
            statusLabel.setForeground(Color.RED);
        } else {
            // Current turn
            status.append("Muove il ").append(gameState.isWhiteTurn() ? "bianco" : "nero");
            
            // Check status
            String result = gameState.getGameResult();
            if (result.contains("check")) {
                status.append(" - ").append(result);
                statusLabel.setForeground(Color.RED);
            } else {
                statusLabel.setForeground(Color.BLACK);
            }
        }
        
        statusLabel.setText(status.toString());
    }
}
