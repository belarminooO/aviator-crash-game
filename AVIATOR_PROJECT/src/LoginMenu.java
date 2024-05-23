import javax.swing.*;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class LoginMenu extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField phoneNumberField;

    public LoginMenu() {
        setTitle("Login Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(468, 555);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));

        JLabel usernameLabel = new JLabel("Name:");
        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameField = new JTextField();
        phoneNumberField = new JTextField();
        passwordField = new JPasswordField();

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(phoneNumberLabel);
        panel.add(phoneNumberField);
        panel.add(passwordLabel);
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(Color.gray);
        JButton signinButton = new JButton("Sign In");
        signinButton.setBackground(Color.gray);

        panel.add(loginButton);
        panel.add(signinButton);
        add(panel);
        setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String phoneNumber = phoneNumberField.getText();

                if (isValidLogin(username, password, phoneNumber)) {
                    double saldo = Usuario.getSaldoFromXML(phoneNumber);
                    if (saldo >= 0) {
                        Usuario usuario = new Usuario(username, password, phoneNumber, saldo);
                        openMainMenu(usuario);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(LoginMenu.this, "Erro ao buscar saldo do usuário.");
                    }
                } else {
                    JOptionPane.showMessageDialog(LoginMenu.this, "Conta não existente");
                    usernameField.setText("");
                    passwordField.setText("");
                    phoneNumberField.setText("");
                }
            }
        });

        signinButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Fecha a janela de login
                SignMenu signMenu = new SignMenu();
                signMenu.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginMenu());
    }

    private boolean isValidLogin(String username, String password, String phoneNumber) {
        try {
            File file = new File("usuarios.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(file);
            doc.getDocumentElement().normalize();
            NodeList nodeList = doc.getElementsByTagName("usuario");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element usuarioElement = (Element) nodeList.item(i);
                String storedUsername = usuarioElement.getElementsByTagName("username").item(0).getTextContent();
                String storedPassword = usuarioElement.getElementsByTagName("password").item(0).getTextContent();
                String storedPhoneNumber = usuarioElement.getElementsByTagName("phoneNumber").item(0).getTextContent();
                if (storedUsername.equals(username) && storedPassword.equals(password) && storedPhoneNumber.equals(phoneNumber)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(LoginMenu.this, "Erro ao verificar login.");
        }
        return false;
    }

    private void openMainMenu(Usuario usuario) {
        // Abre o menu principal da aplicação e passa o usuário logado
        GamePanel gamePanel = new GamePanel();
        gamePanel.updateUserBalance((int) usuario.getSaldo());
        GameWindow gameWindow = new GameWindow(gamePanel);
    }
}
