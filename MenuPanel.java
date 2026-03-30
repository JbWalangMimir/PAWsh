import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
	private Image img;

    	public MenuPanel(Main frame) {

	img = new ImageIcon("Images/mbg.png").getImage();
	ImageIcon pButton = new ImageIcon("Images/play.png");
	ImageIcon lButton = new ImageIcon("Images/leaderboard.png");
	ImageIcon sButton = new ImageIcon("Images/settings.png");
	ImageIcon qButton = new ImageIcon("Images/quit.png");

	setLayout(null);

	JButton playButton = new JButton(pButton);
	playButton.setBounds(550, 290, 300, 60);
	playButton.setMargin(new Insets(0, 0, 0, 0));

	JButton leaderboardButton = new JButton(lButton);
	leaderboardButton.setBounds(550, 360, 300, 60);

	JButton settingsButton = new JButton(sButton);
	settingsButton.setBounds(550, 430, 300, 60);

	JButton quitButton = new JButton(qButton);
	quitButton.setBounds(550, 500, 300, 60);

        playButton.addActionListener(e -> {
            frame.showScreen("difficulty");
        });

	leaderboardButton.addActionListener(e -> {
            frame.showScreen("difficulty");
        });
	
	settingsButton.addActionListener(e -> {
            frame.showScreen("difficulty");
        });

	quitButton.addActionListener(e -> {
            frame.dispose();
        });

        add(playButton);
	add(leaderboardButton);
	add(settingsButton);
	add(quitButton);

	
	
    }

	@Override
    	protected void paintComponent(Graphics g) {
        	super.paintComponent(g);
        	g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
    	}
}