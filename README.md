# 💣 Minesweeper Game

A classic Minesweeper game implementation in Java using Swing GUI.

## 🎮 Game Overview

Minesweeper is a puzzle game where players must clear a rectangular board containing hidden mines without detonating any of them. The game provides numerical clues about the number of neighboring mines in each field.

## ✨ Features

- **9x9 Grid**: Classic Minesweeper board size
- **10 Mines**: Traditional mine count for beginner difficulty
- **Visual Icons**: Custom bomb and flag icons
- **Right-Click Flagging**: Mark suspected mine locations
- **Flood-Fill Algorithm**: Automatically reveals large empty areas
- **Game Over Detection**: Explodes mines when clicked
- **Clean UI**: Simple and intuitive interface

## 🎯 How to Play

### Controls
- **Left Click**: Reveal a cell
- **Right Click**: Toggle flag on/off for suspected mines

### Game Rules
1. **Numbers** (1-8): Indicate how many mines are adjacent to that cell
2. **Empty Cells**: No adjacent mines - automatically reveals surrounding area
3. **Mines** (💣): Game over if clicked
4. **Flags** (🚩): Mark cells you suspect contain mines

### Winning
Clear all cells except the mines to win!

### Losing
Click on a mine and the game ends.

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java Runtime Environment (JRE)

### Installation & Running

1. **Clone the repository:**
   ```bash
   git clone https://github.com/nayanatara07/minesweeper_game.git
   cd minesweeper_game
   ```

2. **Compile the Java file:**
   ```bash
   javac MinesweeperGUI.java
   ```

3. **Run the game:**
   ```bash
   java MinesweeperGUI
   ```

### File Structure
```
minesweeper_game/
├── MinesweeperGUI.java    # Main game logic and GUI
├── icons/
│   ├── bomb.png           # Mine/bomb icon
│   └── red-flag.png       # Flag icon
└── README.md              # This file
```

## 🔧 Technical Details

### Game Board Representation
- **`char[][] board`**: Internal game state
  - `'*'` = Mine
  - `'1'-'8'` = Number of adjacent mines  
  - `' '` = Empty cell (0 adjacent mines)

### Key Algorithms
- **Mine Placement**: Random distribution using `Random.nextInt()`
- **Mine Counting**: 8-directional neighbor checking
- **Flood Fill**: Recursive DFS for revealing empty areas
- **Boundary Checking**: Prevents array out-of-bounds errors

### GUI Components
- **JFrame**: Main window container
- **GridLayout**: 9x9 button grid
- **JButton[][]**: Interactive game cells
- **MouseListener**: Handles left/right click events
- **ImageIcon**: Scales and displays bomb/flag graphics

## 🎨 Customization

### Difficulty Levels
You can modify these constants in `MinesweeperGUI.java`:

```java
private final int rows = 9;     // Board height
private final int cols = 9;     // Board width  
private final int mines = 10;   // Number of mines
```

**Suggested Difficulty Settings:**
- **Beginner**: 9x9 grid, 10 mines
- **Intermediate**: 16x16 grid, 40 mines
- **Expert**: 30x16 grid, 99 mines

### Visual Customization
- Replace `icons/bomb.png` and `icons/red-flag.png` with your own images
- Modify button colors, fonts, and sizes in the `createUI()` method
- Adjust window size in the constructor

## 🐛 Known Issues

- No win condition detection (game continues after clearing all safe cells)
- No mine counter display
- No timer functionality
- Icons must be in the `icons/` directory

## 🚧 Future Enhancements

- [ ] Implement mine counter display
- [ ] Create difficulty selection menu
- [ ] Add high score tracking
- [ ] Add sound effects
- [ ] Create custom themes

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request

## 👨‍💻 Author

**nayanatara07**
- GitHub: [@nayanatara07](https://github.com/nayanatara07)

## 🙏 Acknowledgments

- Classic Minesweeper game by Microsoft
- Java Swing documentation and tutorials
- Open source icon resources

---

**Enjoy playing Minesweeper!** 🎮💥
