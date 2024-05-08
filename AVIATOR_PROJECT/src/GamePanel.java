import Inputs.KeyboardInputs;
import Inputs.MouseInputs;
import javax.swing.*;
import java.awt.*;


public class GamePanel extends JPanel {
    private MouseInputs mouseinputs;
    private int frames = 0;
    private long lastCheck = 0;

    public GamePanel() {
        mouseinputs = new MouseInputs();
        addKeyListener(new KeyboardInputs());
        addMouseListener(mouseinputs);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.fillRect(100, 100, 300, 200);

        frames++;
        if (System.currentTimeMillis() - lastCheck >= 1000){
            lastCheck = System.currentTimeMillis();
            System.out.println("FPS " + frames);
            frames = 0;
        }
        repaint();
    }

}
