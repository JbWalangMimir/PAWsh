import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel {

    final int TILE_SIZE = 96;

    int[][] base;
    int[][] objects;

    int[][] baseOriginal;
    int[][] objectsOriginal;

    int currentLevel = 0;

    int playerRow, playerCol;

    // Images
    Image floorImg, wallImg, goalImg, voidImg;
    Image playerImg, boxImg;

    public GamePanel() {

        setFocusable(true);

        loadImages();
        loadLevel(currentLevel);

        setPreferredSize(new Dimension(base[0].length * TILE_SIZE, base.length * TILE_SIZE));

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP: movePlayer(-1, 0); break;
                    case KeyEvent.VK_DOWN: movePlayer(1, 0); break;
                    case KeyEvent.VK_LEFT: movePlayer(0, -1); break;
                    case KeyEvent.VK_RIGHT: movePlayer(0, 1); break;
                }
                repaint();
            }
        });
    }



public void startGame(int levelIndex) {
    currentLevel = levelIndex;
    loadLevel(currentLevel);

    setPreferredSize(new Dimension(base[0].length * TILE_SIZE, base.length * TILE_SIZE));
    revalidate();
    repaint();
    requestFocusInWindow();
}

    void loadLevel(int levelIndex) {
        base = copyArray(Level.bases[levelIndex]);
        objects = copyArray(Level.objectsList[levelIndex]);

        baseOriginal = copyArray(base);
        objectsOriginal = copyArray(objects);

        findPlayer();
    }

    void loadImages() {
        floorImg = load("Images/sample_tile.png");
        wallImg = load("Images/wall_01.png");
        goalImg = load("Images/sample_goal.png");
        voidImg = load("Images/sampleTile.png"); 
        playerImg = load("Images/01_front.png");
        boxImg = load("Images/samplebox (1).png");
    }

    Image load(String path) {
        ImageIcon icon = new ImageIcon(path);
        if (icon.getIconWidth() == -1) {
            System.out.println("Missing: " + path);
            return null;
        }
        return icon.getImage();
    }


    int[][] copyArray(int[][] src) {
        int[][] copy = new int[src.length][src[0].length];
        for (int i = 0; i < src.length; i++) {
            for (int j = 0; j < src[i].length; j++) {
                copy[i][j] = src[i][j];
            }
        }
        return copy;
    }


    void resetLevel() {
        base = copyArray(baseOriginal);
        objects = copyArray(objectsOriginal);
        findPlayer();
    }


    void findPlayer() {
        for (int r = 0; r < objects.length; r++) {
            for (int c = 0; c < objects[r].length; c++) {
                if (objects[r][c] == Level.PLAYER) {
                    playerRow = r;
                    playerCol = c;
                }
            }
        }
    }

    // --------------------
    // WIN CHECK
    // --------------------
    boolean checkWin() {
        for (int r = 0; r < base.length; r++) {
            for (int c = 0; c < base[r].length; c++) {
                if (base[r][c] == Level.GOAL && objects[r][c] != Level.BOX) {
                    return false;
                }
            }
        }
        return true;
    }

    // --------------------
    // MOVEMENT
    // --------------------
    void movePlayer(int dr, int dc) {

        int newRow = playerRow + dr;
        int newCol = playerCol + dc;

        if (newRow < 0 || newCol < 0 || newRow >= base.length || newCol >= base[0].length) return;

        if (base[newRow][newCol] == Level.WALL || base[newRow][newCol] == Level.VOID) return;

        if (objects[newRow][newCol] == Level.BOX) {

            int boxRow = newRow + dr;
            int boxCol = newCol + dc;

            if (boxRow < 0 || boxCol < 0 || boxRow >= base.length || boxCol >= base[0].length) return;

            if (base[boxRow][boxCol] == Level.WALL || base[boxRow][boxCol] == Level.VOID) return;
            if (objects[boxRow][boxCol] != Level.EMPTY) return;

            objects[boxRow][boxCol] = Level.BOX;
            objects[newRow][newCol] = Level.EMPTY;
        }

        objects[playerRow][playerCol] = Level.EMPTY;

        playerRow = newRow;
        playerCol = newCol;

        objects[playerRow][playerCol] = Level.PLAYER;

        // 🔥 NEXT LEVEL LOGIC
        if (checkWin()) {
            JOptionPane.showMessageDialog(this, "Level Complete!");

            currentLevel++;

            if (currentLevel >= Level.bases.length) {
                JOptionPane.showMessageDialog(this, "You finished ALL levels!");
                currentLevel = 0;
            }

            loadLevel(currentLevel);
            setPreferredSize(new Dimension(base[0].length * TILE_SIZE, base.length * TILE_SIZE));
            revalidate();
        }
    }

    // --------------------
    // DRAWING
    // --------------------
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int r = 0; r < base.length; r++) {
            for (int c = 0; c < base[r].length; c++) {

                int x = c * TILE_SIZE;
                int y = r * TILE_SIZE;

                if (base[r][c] == Level.VOID) {
                    draw(g, voidImg, x, y, Color.BLACK);
                    continue;
                }

                if (base[r][c] == Level.WALL) {
                    draw(g, wallImg, x, y, Color.DARK_GRAY);
                } else if (base[r][c] == Level.GOAL) {
                    draw(g, goalImg, x, y, Color.YELLOW);
                } else {
                    draw(g, floorImg, x, y, Color.LIGHT_GRAY);
                }

                if (objects[r][c] == Level.BOX) {
                    draw(g, boxImg, x, y, Color.ORANGE);
                }

                if (objects[r][c] == Level.PLAYER) {
                    draw(g, playerImg, x, y, Color.BLUE);
                }
            }
        }
    }

    void draw(Graphics g, Image img, int x, int y, Color fallback) {
        if (img != null) {
            g.drawImage(img, x, y, TILE_SIZE, TILE_SIZE, null);
        } else {
            g.setColor(fallback);
            g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
        }
    }
}