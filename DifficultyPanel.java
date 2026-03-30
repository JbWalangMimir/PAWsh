import javax.swing.*;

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

	JButton back = new JButton("Back to Menu");
	back.setBounds(0,0,150,50);

        easy.addActionListener(e -> {
		frame.gamePanel.startGame(0);
		frame.showScreen("game");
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