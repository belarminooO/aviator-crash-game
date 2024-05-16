import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.swing.*;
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

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Desenhar texto "Log in" no canto superior esquerdo
                g.setColor(Color.BLACK);
                g.setFont(new Font("Arial", Font.BOLD, 12));
                g.drawString("Iniciar Sessão", 10, 10); // Posição do canto superior esquerdo
            }
        };

        panel.setLayout(new GridLayout(4, 2)); // Layout de grade para campos de texto e botões

        // Labels
        JLabel usernameLabel = new JLabel("Name:");
        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        JLabel passwordLabel = new JLabel("Password:");

        // Text Fields
        usernameField = new JTextField();
        phoneNumberField = new JTextField();
        passwordField = new JPasswordField();

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(phoneNumberLabel);
        panel.add(phoneNumberField);
        panel.add(passwordLabel);
        panel.add(passwordField);

        // Buttons
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(Color.gray);
        JButton signinButton = new JButton("signin");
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
                    openMainMenu();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginMenu.this, "Login ou senha incorretos.");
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

    private void openMainMenu() {
        // Abre o menu principal da aplicação
        GamePanel gamePanel = new GamePanel();
        GameWindow gameWindow = new GameWindow(gamePanel); // Supondo que GameWindow seja a janela principal do jogo
    }
}
