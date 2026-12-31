/**
 * Author - Belarmino Sacate
 */

import javax.swing.*;
import java.io.File;

public class Main {

    public static void main(String[] args) {
        UsuarioXML usuarios = new UsuarioXML(new File("usuarios.xml"));

        SwingUtilities.invokeLater(() -> new LoginMenu(usuarios).setVisible(true));
    }
}
