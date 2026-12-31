/**
 * Author - Belarmino Sacate
 */

import javax.swing.JFrame;

public class GameWindow {

    /**
     * criacao das dimensoes da janela principal
     * @param gamePanel, janela principal jogo
     */
    public GameWindow(GamePanel gamePanel) {
        JFrame jframe = new JFrame("Aviator");
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setSize(1080, 720);
        jframe.add(gamePanel);
        jframe.setLocationRelativeTo(null);
        jframe.setVisible(true);
    }
}
