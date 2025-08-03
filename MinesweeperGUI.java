import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class MinesweeperGUI extends JFrame {
    private final int rows = 9, cols = 9, mines = 10;
    private JButton[][] buttons = new JButton[rows][cols];
    private char[][] board;
    private boolean[][] revealed;
    private boolean gameOver = false;
    private boolean gameStarted = false;

    // Icons
    private ImageIcon bombIcon;
    private ImageIcon flagIcon;
    
    // Timer components
    private javax.swing.Timer gameTimer;
    private JLabel timeLabel;
    private int elapsedSeconds = 0;
    private final int TIME_LIMIT = 300; // 5 minutes in seconds
    
    // UI components
    private JButton restartButton;

    public MinesweeperGUI() {
        setTitle("Minesweeper");
        setSize(500, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setupTimer();
        loadIcons();
        initBoard();
        createUI();
    }

    // Setup timer functionality
    private void setupTimer() {
        timeLabel = new JLabel("Time: 5:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timeLabel.setOpaque(true);
        timeLabel.setBackground(Color.LIGHT_GRAY);
        timeLabel.setBorder(BorderFactory.createLoweredBevelBorder());
        
        gameTimer = new javax.swing.Timer(1000, e -> {
            elapsedSeconds++;
            int remainingSeconds = TIME_LIMIT - elapsedSeconds;
            
            if (remainingSeconds <= 0) {
                timeOut();
            } else {
                int minutes = remainingSeconds / 60;
                int seconds = remainingSeconds % 60;
                timeLabel.setText(String.format("Time: %d:%02d", minutes, seconds));
                
                // Change color when time is running low
                if (remainingSeconds <= 30) {
                    timeLabel.setBackground(Color.RED);
                    timeLabel.setForeground(Color.WHITE);
                } else if (remainingSeconds <= 60) {
                    timeLabel.setBackground(Color.ORANGE);
                    timeLabel.setForeground(Color.BLACK);
                }
            }
        });
    }

    // Handle time out
    private void timeOut() {
        gameOver = true;
        gameTimer.stop();
        JOptionPane.showMessageDialog(
            this,
            "⏰ Time's up! You ran out of time!\nBetter luck next time!",
            "Time Out",
            JOptionPane.WARNING_MESSAGE
        );
        
        // Reveal all mines
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == '*') {
                    buttons[i][j].setIcon(bombIcon);
                    buttons[i][j].setEnabled(false);
                }
            }
        }
    }

    // Load bomb and flag icons
    private void loadIcons() {
        bombIcon = new ImageIcon("icons/bomb.png");
        bombIcon = new ImageIcon(bombIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));

        flagIcon = new ImageIcon("icons/red-flag.png");
        flagIcon = new ImageIcon(flagIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    }

    // Initialize board with mines and numbers
    private void initBoard() {
        board = new char[rows][cols];
        revealed = new boolean[rows][cols];

        for (int i = 0; i < rows; i++)
            Arrays.fill(board[i], ' ');

        // Place mines randomly
        Random rand = new Random();
        int placed = 0;
        while (placed < mines) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);
            if (board[r][c] != '*') {
                board[r][c] = '*';
                placed++;
            }
        }

        // Fill numbers based on adjacent mines
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] != '*') {
                    int count = countMines(i, j);
                    board[i][j] = (count == 0) ? ' ' : (char) ('0' + count);
                }
            }
        }
    }

    private int countMines(int r, int c) {
        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = r + dr, nc = c + dc;
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] == '*')
                    count++;
            }
        }
        return count;
    }

    // Create the grid of buttons
    private void createUI() {
        setLayout(new BorderLayout());
        
        // Create top panel with timer and restart button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(timeLabel, BorderLayout.CENTER);
        
        restartButton = new JButton("New Game");
        restartButton.setFont(new Font("Arial", Font.BOLD, 14));
        restartButton.addActionListener(e -> restartGame());
        topPanel.add(restartButton, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Create game board panel
        JPanel gamePanel = new JPanel(new GridLayout(rows, cols));
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 18));
                int r = i, c = j;

                btn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if (gameOver) return;

                        // Start timer on first click
                        if (!gameStarted) {
                            gameStarted = true;
                            gameTimer.start();
                        }

                        // Right-click for flag
                        if (SwingUtilities.isRightMouseButton(e)) {
                            if (!revealed[r][c]) {
                                btn.setIcon(btn.getIcon() == null ? flagIcon : null);
                            }
                        }
                        // Left-click to reveal
                        else {
                            revealCell(r, c);
                        }
                    }
                });

                buttons[i][j] = btn;
                gamePanel.add(btn);
            }
        }
        
        add(gamePanel, BorderLayout.CENTER);
    }
    
    // Restart the game
    private void restartGame() {
        // Stop current timer
        if (gameTimer != null && gameTimer.isRunning()) {
            gameTimer.stop();
        }
        
        // Reset game state
        gameOver = false;
        gameStarted = false;
        elapsedSeconds = 0;
        
        // Reset timer display
        timeLabel.setText("Time: 5:00");
        timeLabel.setBackground(Color.LIGHT_GRAY);
        timeLabel.setForeground(Color.BLACK);
        
        // Reset all buttons
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                buttons[i][j].setEnabled(true);
                buttons[i][j].setText("");
                buttons[i][j].setIcon(null);
            }
        }
        
        // Reset board arrays
        revealed = new boolean[rows][cols];
        
        // Generate new board
        initBoard();
    }

    // Reveal cell with DFS for empty areas
    private void revealCell(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || revealed[r][c]) return;

        revealed[r][c] = true;
        buttons[r][c].setEnabled(false);
        buttons[r][c].setIcon(null); // Remove flag if present

        if (board[r][c] == '*') {
            buttons[r][c].setIcon(bombIcon);
            gameOver();
            return;
        }

        if (board[r][c] != ' ') {
            buttons[r][c].setText(String.valueOf(board[r][c]));
            checkWin(); // Check for victory after revealing a numbered cell
            return;
        }

        // Empty cell → DFS flood fill
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr != 0 || dc != 0) revealCell(r + dr, c + dc);
            }
        }
        
        // Check for victory after flood fill
        checkWin();
    }

    // Check if player has won
    private void checkWin() {
        int revealedCells = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (revealed[i][j]) {
                    revealedCells++;
                }
            }
        }
        
        // Win condition: all non-mine cells revealed
        if (revealedCells == (rows * cols - mines)) {
            gameOver = true;
            gameTimer.stop();
            JOptionPane.showMessageDialog(
                this,
                "🎉 Congratulations! You won!\nTime remaining: " + 
                ((TIME_LIMIT - elapsedSeconds) / 60) + ":" + 
                String.format("%02d", (TIME_LIMIT - elapsedSeconds) % 60),
                "Victory!",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void gameOver() {
        gameOver = true;
        gameTimer.stop(); // Stop the timer
        JOptionPane.showMessageDialog(
        this,
        "💥 Boom! You hit a mine!\nBetter luck next time!",
        "Game Over",
        JOptionPane.ERROR_MESSAGE
    );
        // Reveal all mines
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == '*') {
                    buttons[i][j].setIcon(bombIcon);
                    buttons[i][j].setEnabled(false);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MinesweeperGUI().setVisible(true));
    }
}
