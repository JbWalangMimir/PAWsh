import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;


public class GamePanel extends JPanel {
	
   	final int TILE_SIZE = 96;

    	int[][] baseOriginal;
    	int[][] objectsOriginal;

	int[][] base;
	int[][] objects;

	int moveCount = 0;
	int elapsedSeconds = 0;
	boolean levelCompleted = false;

	Timer timer;

    	int currentLevel = 0;

    	int playerRow, playerCol;	

      	Image floorImg, wallImg, goalImg, voidImg;
    	Image playerImg, boxImg;


	private Main frame;
	boolean isMedium = false;
    	public GamePanel(Main frame) {
		
		setLayout(null);

		ImageIcon ricon = new ImageIcon("Images/menu.png");
		Image sricon = ricon.getImage().getScaledInstance(100,100, Image.SCALE_SMOOTH);
		ImageIcon mnu = new ImageIcon(sricon);

		JButton menu = new JButton(mnu);
		menu.setToolTipText("Menu");
		menu.setBounds(20,20,100,100);
		menu.setBorderPainted(false);
        	menu.setFocusPainted(false);
        	menu.setContentAreaFilled(false);
	
		JPanel IFace = new JPanel();
		IFace.setLayout(new GridBagLayout()); 
		IFace.setBackground(new Color(0,0,0,150));
		IFace.setBounds(300, 50, 400, 400);
		IFace.setVisible(false);

		JPanel Menu = new JPanel();
		Menu.setLayout(new BoxLayout(Menu, BoxLayout.Y_AXIS));
		Menu.setPreferredSize(new Dimension(380, 380));
		Menu.setBackground(Color.LIGHT_GRAY);
		Menu.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
		Menu.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		ImageIcon resume = new ImageIcon("Images/resume.png");
		JButton rsumButton = new JButton(resume);
		rsumButton.setPreferredSize(new Dimension(100, 50));
		rsumButton.setMaximumSize(new Dimension(200, 50));
		rsumButton.setToolTipText("Continue current level");
        	rsumButton.setFocusPainted(false);
        	rsumButton.setContentAreaFilled(false);

		ImageIcon retry = new ImageIcon("Images/retry.png");
		JButton rtryButton = new JButton(retry);
		rsumButton.setPreferredSize(new Dimension(100, 50));
		rsumButton.setMaximumSize(new Dimension(200, 50));
		rtryButton.setToolTipText("Retry level");
        	rtryButton.setFocusPainted(false);
        	rtryButton.setContentAreaFilled(false);

		ImageIcon home = new ImageIcon("Images/Home.png");
		JButton hmeButton = new JButton(home);
		rsumButton.setPreferredSize(new Dimension(100, 50));
		rsumButton.setMaximumSize(new Dimension(200, 50));
		hmeButton.setToolTipText("Return to title screen");
        	hmeButton.setFocusPainted(false);
        	hmeButton.setContentAreaFilled(false);

		ImageIcon difRtrn = new ImageIcon("Images/Diff.png");
		JButton dfclt = new JButton(difRtrn);
		rsumButton.setPreferredSize(new Dimension(100, 50));
		rsumButton.setMaximumSize(new Dimension(200, 50));
		dfclt.setToolTipText("Return to game modes");
        	dfclt.setFocusPainted(false);
        	dfclt.setContentAreaFilled(false);

		rsumButton.setAlignmentX(Component.CENTER_ALIGNMENT);
rtryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
hmeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
dfclt.setAlignmentX(Component.CENTER_ALIGNMENT);

		Menu.add(rsumButton);
Menu.add(Box.createVerticalStrut(15)); 
Menu.add(rtryButton);
Menu.add(Box.createVerticalStrut(15));
Menu.add(hmeButton);
Menu.add(Box.createVerticalStrut(15));
Menu.add(dfclt);

		IFace.add(Menu);
	
		add(IFace);

		rsumButton.addActionListener(ep -> {
			System.out.println("Current level resumed");
			IFace.setVisible(false);
		});

		rtryButton.addActionListener(ep -> {
			System.out.println("Current level reset");
			startGame(currentLevel);
			IFace.setVisible(false);
		});

		hmeButton.addActionListener(ep -> {
			System.out.println("Returned to title screen");
			frame.showScreen("menu");
			IFace.setVisible(false);
		});

		dfclt.addActionListener(ep -> {
			System.out.println("Returned to Difficulty");
			frame.showScreen("difficulty");
		});

		menu.addActionListener(e -> {
			System.out.print("Yes");
			IFace.setVisible(true);
			IFace.requestFocusInWindow();
        	});
        	
		
		add(menu);
		
		this.frame = frame;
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

    	moveCount = 0;
    	elapsedSeconds = 0;
    	levelCompleted = false;

    	if (timer != null) timer.stop();

    	timer = new Timer(1000, e -> {
        	elapsedSeconds++;
        	repaint();
    	});
    	timer.start();

    	setPreferredSize(new Dimension(base[0].length * TILE_SIZE, base.length * TILE_SIZE));
    	revalidate();
    	repaint();

	SwingUtilities.invokeLater(() -> {
    	requestFocusInWindow();
	});

	setFocusable(true);
	setFocusTraversalKeysEnabled(false);
}

	void loadLevel(int levelIndex) {

    if (isMedium) {
        base = copyArray(Level.basesM[levelIndex]);
        objects = copyArray(Level.objectsM[levelIndex]);
    } else {
        base = copyArray(Level.bases[levelIndex]);
        objects = copyArray(Level.objects[levelIndex]);
    }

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
		moveCount++;

        	objects[playerRow][playerCol] = Level.PLAYER;

        	if (!levelCompleted && checkWin()) {
    			levelCompleted = true;
    			timer.stop();

			String[] options;
			
			boolean isLastLvl = (currentLevel + 1 >= Level.bases.length);
			
			if (isLastLvl) {
				options = new String[]{"Retry", "Proceed", "Menu"};
			} else {
				options = new String[]{"Retry", "Next Level", "Menu"};
			}


    			
			int choice = JOptionPane.showOptionDialog(this, "Level Complete!\n Moves: " + moveCount + "\nTime: " + elapsedSeconds + "s", "Level Finished",
			JOptionPane.DEFAULT_OPTION,
			JOptionPane.INFORMATION_MESSAGE,
			null,
			options,
			options[0]
			);

			if (choice == 0) {
        			startGame(currentLevel); 
    			} 
			else if (choice == 1) {
            			if(!isLastLvl) {
					startGame(currentLevel + 1);
				} else {
            				choice = JOptionPane.showOptionDialog(this, "You cleared ALL levels in Easy Mode", "All Levels Cleared",
						JOptionPane.DEFAULT_OPTION,
						JOptionPane.QUESTION_MESSAGE,
						null,
						options,
						options[0]
						);
						
						if (choice == 0) {
							startGame(currentLevel);
						} else if (choice == 1) {
							frame.gamePanel.isMedium = true;
							frame.gamePanel.startGame(0);
        						frame.showScreen("game");
						} else {
							frame.showScreen("difficulty");
						}		
						
				}
    			}

            	loadLevel(currentLevel);
            	setPreferredSize(new Dimension(base[0].length * TILE_SIZE, base.length * TILE_SIZE));
            	revalidate();
        	}
    	}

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

		g.setColor(Color.BLACK);
		g.setFont(new Font("Arial", Font.BOLD, 20));

		g.drawString("Moves: " + moveCount, 750, 90);
		g.drawString("Time: " + elapsedSeconds + "s", 750, 120);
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