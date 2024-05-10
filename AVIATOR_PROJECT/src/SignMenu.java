import javax.swing.*;
import java.awt.*;

public class SignMenu extends JFrame {

    public SignMenu(){
        setTitle("Signin Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(466, 794);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));
    }


}
