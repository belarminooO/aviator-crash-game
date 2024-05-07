import javax.swing.JFrame;


public class GameWindow {
private JFrame jframe;

    public GameWindow (GamePanel gamePanel){
        jframe = new JFrame();
        jframe.setSize(998, 951);
        jframe.add(gamePanel);
        jframe.setLocationRelativeTo(null);
        jframe.add(gamePanel);
        jframe.setVisible(true);
    }

}
