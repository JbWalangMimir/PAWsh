import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
	public GamePanel gamePanel;
    CardLayout layout = new CardLayout();
    JPanel container = new JPanel(layout);
	

    public Main () {
        setTitle("Sokoban Game");
        setSize(900, 783);
	setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MenuPanel menu = new MenuPanel(this);
        DifficultyPanel difficulty = new DifficultyPanel(this);
	easyLevels easylvl = new easyLevels(this);

        container.add(menu, "menu");
        container.add(difficulty, "difficulty");
	container.add(easylvl, "easylvl");

	gamePanel = new GamePanel();
	container.add(gamePanel, "game");

        add(container);
        setVisible(true);
    }

    public void showScreen(String name) {
        layout.show(container, name);
    }

    public static void main(String[] args) {
        new Main();
    }
}