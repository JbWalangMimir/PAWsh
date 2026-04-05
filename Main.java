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
	LeaderBrd ldrBrd = new LeaderBrd(this);
	easyLevels easylvl = new easyLevels(this);
	mediumLevels mediumlvl = new mediumLevels(this);
	Settings settings = new Settings(this);

        container.add(menu, "menu");
        container.add(difficulty, "difficulty");
	container.add(easylvl, "easylvl");
	container.add(mediumlvl, "mediumlvl");
	container.add(ldrBrd, "ldrBrd");
	container.add(settings, "settings");

	gamePanel = new GamePanel(this);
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