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

    // Icons
    private ImageIcon bombIcon;
    private ImageIcon flagIcon;

    public MinesweeperGUI() {
        setTitle("Minesweeper");
        setSize(500, 500);
        setLayout(new GridLayout(rows, cols));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadIcons();
        initBoard();
        createUI();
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
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 18));
                int r = i, c = j;

                btn.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {
                        if (gameOver) return;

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
                add(btn);
            }
        }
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
            return;
        }

        // Empty cell → DFS flood fill
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr != 0 || dc != 0) revealCell(r + dr, c + dc);
            }
        }
    }

    private void gameOver() {
        gameOver = true;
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
