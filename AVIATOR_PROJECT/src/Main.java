/**
 * Author - Belarmino Sacate
 */


import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                /**
                 * abertura do menu login
                 */
                LoginMenu loginMenu = new LoginMenu();
                loginMenu.setVisible(true);
            }
        });
    }
}