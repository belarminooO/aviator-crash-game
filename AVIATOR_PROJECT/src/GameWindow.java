/**
 * Author - Belarmino Sacate
 */

import javax.swing.JFrame;

public class GameWindow {
    private JFrame jframe;

    /**
     * criacao das dimensoes da janela principal
     * @param gamePanel, janela principal jogo
     */
    public GameWindow (GamePanel gamePanel){
        jframe = new JFrame();
        jframe.setSize(1080, 720);
        jframe.add(gamePanel);
        jframe.setLocationRelativeTo(null);
        jframe.add(gamePanel);
        jframe.setVisible(true);
    }

}