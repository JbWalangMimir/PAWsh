import javax.swing.*;
import java.awt.*;

public class Settings extends JPanel {
    public Settings(Main frame) {

	ImageIcon ricon = new ImageIcon("Images/back.png");
	Image sricon = ricon.getImage().getScaledInstance(100,100, Image.SCALE_SMOOTH);
	ImageIcon bck = new ImageIcon(sricon);
	
	JButton back = new JButton(bck);
	back.setToolTipText("Return to Menu");
	back.setBounds(20,20,100,100);
	back.setBorderPainted(false);
        back.setFocusPainted(false);
        back.setContentAreaFilled(false);


	back.addActionListener(e -> {
		frame.gamePanel.startGame(0);
		frame.showScreen("menu");
		frame.gamePanel.requestFocusInWindow();
        });

	add(back);
	setLayout(null);
    }
}