package chess.ui;

import chess.game.GameManager;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import static java.lang.System.exit;


public class MainMenuFrame extends JFrame {
    private static final int WINDOW_WIDTH = 500;
    private static final int WINDOW_HEIGHT = 600;
    private boolean isAIEnabled = false;
    
    public MainMenuFrame(){
        System.out.println("Avviato");
        initializeFrame();
        try {
            setIconImage(ImageIO.read(new File("out/king.png")));
        }
        catch (IOException e) {
            exit(1);
        }
        createComponents();
        setVisible(true);
    }
    
    private void initializeFrame() {
        setTitle("Scacchi");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        

        getContentPane().setBackground(new Color(240, 240, 240));
    }
    
    private void createComponents() {
        setLayout(new BorderLayout());

        JPanel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);

        JPanel menuPanel = createMenuPanel();
        add(menuPanel, BorderLayout.CENTER);

    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(139, 69, 19)); // Brown chess color
        panel.setPreferredSize(new Dimension(WINDOW_WIDTH, 150));
        panel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("♔ Scacchi ♛", JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 240, 240));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        Dimension buttonSize = new Dimension(250, 50);
        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        JButton newGameButton = new JButton("Nuova partita");
        newGameButton.setPreferredSize(buttonSize);
        newGameButton.setFont(buttonFont);
        newGameButton.setBackground(new Color(34, 139, 34));
        newGameButton.setForeground(Color.WHITE);
        newGameButton.addActionListener(_ -> {
            showNewGameOptions();
        });


        JButton exitButton = new JButton("Esci");
        exitButton.setPreferredSize(buttonSize);
        exitButton.setFont(buttonFont);
        exitButton.setBackground(new Color(220, 20, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.addActionListener(_ -> exit(0));

        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.gridx = 0;
        
        gbc.gridy = 0;
        panel.add(newGameButton, gbc);
        
        gbc.gridy = 1;
        panel.add(exitButton, gbc);
        
        return panel;
    }

    
    private void showNewGameOptions() {
        JDialog gameDialog = new JDialog(this, "Modalità di gioco", true);
        gameDialog.setSize(400, 300);
        gameDialog.setLocationRelativeTo(this);
        gameDialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel titleLabel = new JLabel("Scegli modalità di gioco", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.insets = new Insets(20, 0, 20, 0);
        gameDialog.add(titleLabel, gbc);
        
        // Bottoni
        Dimension buttonSize = new Dimension(180, 50);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);
        
        JButton humanVsHumanButton = new JButton("1 vs 1");
        humanVsHumanButton.setPreferredSize(buttonSize);
        humanVsHumanButton.setFont(buttonFont);
        humanVsHumanButton.setBackground(new Color(70, 130, 180));
        humanVsHumanButton.setForeground(Color.WHITE);
        humanVsHumanButton.addActionListener(_ -> {
            gameDialog.dispose();
            startHumanVsHuman();
        });
        
        JButton humanVsAIButton = new JButton("1 vs Computer");
        humanVsAIButton.setPreferredSize(buttonSize);
        humanVsAIButton.setFont(buttonFont);
        humanVsAIButton.setBackground(new Color(255, 140, 0));
        humanVsAIButton.setForeground(Color.WHITE);
        humanVsAIButton.addActionListener(_ -> {
            gameDialog.dispose();
            startHumanVsAI();
        });
        
        gbc.gridwidth = 1; gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 1;
        gameDialog.add(humanVsHumanButton, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gameDialog.add(humanVsAIButton, gbc);

        JButton cancelButton = new JButton("Indietro");
        cancelButton.setPreferredSize(new Dimension(120, 30));
        cancelButton.addActionListener(_ -> gameDialog.dispose());
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.insets = new Insets(20, 0, 10, 0);
        gameDialog.add(cancelButton, gbc);
        
        gameDialog.setVisible(true);
    }
    
    private void startHumanVsHuman() {
        // Nomi giocatori
        String player1Name = JOptionPane.showInputDialog(this, "Inserisci nome (Bianco):", "Giocatore 1", JOptionPane.QUESTION_MESSAGE);
        if (player1Name == null || player1Name.trim().isEmpty()) {
            player1Name = "Giocatore 1";
        }
        
        String player2Name = JOptionPane.showInputDialog(this, "Inserisci nome (Nero):", "Giocatore 2", JOptionPane.QUESTION_MESSAGE);
        if (player2Name == null || player2Name.trim().isEmpty()) {
            player2Name = "Giocatore 2";
        }
        this.isAIEnabled = false;
        
        // Start game
        startGame(player1Name.trim(), player2Name.trim(), false);
    }
    
    private void startHumanVsAI() {
        // Nome
        String playerName = JOptionPane.showInputDialog(this, "Inserisci nome:", "Nome Giocatore", JOptionPane.QUESTION_MESSAGE);
        if (playerName == null || playerName.trim().isEmpty()) {
            playerName = "Giocatore";
        }

        this.isAIEnabled = true;

        startGame(playerName.trim(), "Computer", true);
    }
    
    private void startGame(String whiteName, String blackName, boolean isAIGame) {
        this.setVisible(false);
        
        GameManager gameManager = new GameManager(isAIGame);
        gameManager.setPlayerNames(whiteName, blackName);

        getFrame(gameManager);
    }

    private void getFrame(GameManager gameManager) {
        //Crea frame
        ChessFrame chessFrame = new ChessFrame(gameManager,isAIEnabled);
        chessFrame.setVisible(true);

        chessFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        chessFrame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                chessFrame.dispose();
                MainMenuFrame.this.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        MainMenuFrame frame = new MainMenuFrame();
        frame.setVisible(true);
    }
}