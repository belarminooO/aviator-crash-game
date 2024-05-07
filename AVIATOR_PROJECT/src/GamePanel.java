import Inputs.KeyboardInputs;
import Inputs.MouseInputs;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private MouseInputs mouseinputs;

    public GamePanel() {
        mouseinputs = new MouseInputs();
        addKeyListener(new KeyboardInputs());
        addMouseListener(mouseinputs);
    }

//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        printFigura(g);
//    }

//    public void printFigura(Graphics g) {
//        g.fillRect(100, 100, 300, 200);
//    }




}
