import javax.swing.*;

public class easyLevels extends JPanel {
    public easyLevels(Main frame) {

        for (int i = 1; i <= 10; i++) {
            int level = i; 

            JButton levelButton = new JButton(String.valueOf(level));

            levelButton.addActionListener(e -> {
                frame.gamePanel.startGame(level); 
            });

            add(levelButton);
        }
    }
}