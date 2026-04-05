import javax.swing.*;
import java.awt.*;

public class easyLevels extends JPanel {
    	public easyLevels(Main frame) {

		ImageIcon ricon = new ImageIcon("Images/back.png");
		Image sricon = ricon.getImage().getScaledInstance(100,100, Image.SCALE_SMOOTH);
		ImageIcon bck = new ImageIcon(sricon);

		JButton back = new JButton(bck);
		back.setToolTipText("Return to Menu");
		back.setBounds(20,20,100,100);
		back.setBorderPainted(false);
        	back.setFocusPainted(false);
        	back.setContentAreaFilled(false);

        	for (int i = 1; i <= Level.bases.length; i++) {
    			int level = i;
			System.out.println(Level.bases.length);

    JButton levelButton = new JButton(String.valueOf(level));

    int col = (i - 1) % 5;   
    int row = (i - 1) / 5;   

    int x = 200 + col * 100;   
    int y = 200 + row * 100;  

    levelButton.setBounds(x, y, 80, 80);

    levelButton.addActionListener(e -> {
        frame.gamePanel.isMedium = false;
frame.gamePanel.startGame(level - 1);
        frame.showScreen("game");

        SwingUtilities.invokeLater(() -> {
            frame.gamePanel.requestFocusInWindow();
        });
    });

    add(levelButton);
}
	back.addActionListener(e -> {
		frame.gamePanel.startGame(0);
		frame.showScreen("difficulty");
		frame.gamePanel.requestFocusInWindow();
        });

	add(back);
	setLayout(null);
    	}
}