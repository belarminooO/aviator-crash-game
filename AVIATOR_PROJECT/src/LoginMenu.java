import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class LoginMenu extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField phoneNumberField;

    public LoginMenu() {
        setTitle("Login Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));

        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField();
        panel.add(usernameLabel);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();
        panel.add(passwordLabel);
        panel.add(passwordField);

        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        phoneNumberField = new JTextField();
        panel.add(phoneNumberLabel);
        panel.add(phoneNumberField);

        JButton loginButton = new JButton("Login/CreateAccount");

        JButton signinButton = new JButton("Sign in");

        signinButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openSigninMenu();
            }
        });
        panel.add(signinButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String phoneNumber = phoneNumberField.getText();

                if (!username.isEmpty() && !password.isEmpty() && !phoneNumber.isEmpty()) {
                    // Se os campos estiverem preenchidos, criar um objeto Usuario
                    Usuario usuario = new Usuario(username, password, phoneNumber,150);
                    // Salvar os dados do usuário em um arquivo XML
                    salvarUsuarioEmXML(usuario);
                } else {
                    JOptionPane.showMessageDialog(LoginMenu.this, "Por favor, preencha todos os campos.");
                }

                // Verificar se os dados de login são válidos
                if (isValidLogin(username, password, phoneNumber)) {
                    // Se os dados forem válidos, abrir o menu principal
                    dispose(); // Fechar o menu de login
                    openMainMenu();
                } else {
                    JOptionPane.showMessageDialog(LoginMenu.this, "Dados de login inválidos. Por favor, tente novamente.");
                }
            }
        });
        panel.add(loginButton);

        add(panel);
        setVisible(true);
    }

    private boolean isValidLogin(String username, String password, String phoneNumber) {
        // Aqui você pode adicionar a lógica para validar os dados de login.
        // Por exemplo, verificar se o nome de usuário e a senha correspondem a um usuário existente no sistema.
        // Por simplicidade, vamos apenas verificar se todos os campos estão preenchidos.

        return !username.isEmpty() && !password.isEmpty() && !phoneNumber.isEmpty();
    }

    private void openMainMenu() {
        // Aqui você pode abrir o menu principal da sua aplicação
        GamePanel gamePanel = new GamePanel();
        GameWindow gameWindow = new GameWindow(gamePanel); // Supondo que GameWindow seja a janela principal do jogo
    }

    private void openSigninMenu() {
        SignMenu signinMenu = new SignMenu();
        signinMenu.setVisible(true);
    }


    private void salvarUsuarioEmXML(Usuario usuario) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();

            // Elemento raiz
            Element rootElement = doc.createElement("usuarios");
            doc.appendChild(rootElement);

            // Elemento usuário
            Element usuarioElement = doc.createElement("usuario");
            rootElement.appendChild(usuarioElement);

            // Adicionando os atributos do usuário como elementos filhos
            Element usernameElement = doc.createElement("username");
            usernameElement.appendChild(doc.createTextNode(usuario.getUsername()));
            usuarioElement.appendChild(usernameElement);

            Element passwordElement = doc.createElement("password");
            passwordElement.appendChild(doc.createTextNode(usuario.getPassword()));
            usuarioElement.appendChild(passwordElement);

            Element phoneNumberElement = doc.createElement("phoneNumber");
            phoneNumberElement.appendChild(doc.createTextNode(String.valueOf(usuario.getPhoneNumber())));
            usuarioElement.appendChild(phoneNumberElement);


            System.out.println("Usuário salvo em XML com sucesso.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(LoginMenu.this, "Erro ao salvar usuário em XML.");
        }
    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginMenu();
            }
        });
    }
}
