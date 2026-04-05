import javax.swing.*;
import java.awt.*;

public class DifficultyPanel extends JPanel {
    public DifficultyPanel(Main frame) {

	ImageIcon eDif = new ImageIcon("Images/boxE.png");
	ImageIcon mDif = new ImageIcon("Images/boxM.png");
	ImageIcon hDif = new ImageIcon("Images/boxH.png");	

        JButton easy = new JButton(eDif);
	easy.setBounds(160, 250, 160, 160);

        JButton medium = new JButton(mDif);
	medium.setBounds(370, 250, 160, 160);

        JButton hard = new JButton(hDif);
	hard.setBounds(580, 250, 160, 160);

	ImageIcon ricon = new ImageIcon("Images/back.png");
	Image sricon = ricon.getImage().getScaledInstance(100,100, Image.SCALE_SMOOTH);
	ImageIcon bck = new ImageIcon(sricon);

	JButton back = new JButton(bck);
	back.setToolTipText("Return to Menu");
	back.setBounds(20,20,100,100);
	back.setBorderPainted(false);
        back.setFocusPainted(false);
        back.setContentAreaFilled(false);

        easy.addActionListener(e -> {
		frame.gamePanel.startGame(0);
		frame.showScreen("easylvl");
		frame.gamePanel.requestFocusInWindow();
        });

	medium.addActionListener(e -> {
		frame.gamePanel.startGame(0);
		frame.showScreen("mediumlvl");
		frame.gamePanel.requestFocusInWindow();
        });

	back.addActionListener(e -> {
		frame.gamePanel.startGame(0);
		frame.showScreen("menu");
		frame.gamePanel.requestFocusInWindow();
        });

        add(easy);
        add(medium);
        add(hard);
	add(back);
	setLayout(null);
    }
}