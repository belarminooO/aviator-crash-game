import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.swing.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class SignMenu extends JFrame {

    public SignMenu() {
        setTitle("Signin Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(468, 555);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2)); // Aumentei o número de linhas para incluir o campo de confirmação de senha

        // Labels
        JLabel nameLabel = new JLabel("Name:");
        JLabel phoneLabel = new JLabel("Phone Number:");
        JLabel passwordLabel = new JLabel("Password:");
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:"); // Adicionado rótulo para confirmação de senha

        // Text Fields
        JTextField usernameField = new JTextField();
        JTextField phoneNumberField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JPasswordField confirmPasswordField = new JPasswordField(); // Adicionado campo de confirmação de senha

        panel.add(nameLabel);
        panel.add(usernameField);
        panel.add(phoneLabel);
        panel.add(phoneNumberField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(confirmPasswordLabel);
        panel.add(confirmPasswordField); // Adicionado campo de confirmação de senha

        // Buttons (assuming you'll have buttons for registration)
        JButton registerButton = new JButton("Register");
        registerButton.setBackground(Color.gray);
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(Color.gray);

        panel.add(registerButton);
        panel.add(cancelButton);

        add(panel);
        setVisible(true);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String confirmPassword = new String(confirmPasswordField.getPassword()); // Obtém a senha confirmada
                String phoneNumber = phoneNumberField.getText();


                if (isValidLogin(username, password, phoneNumber, confirmPassword)) {
                    // Abre a janela principal
                    Usuario usuario = new Usuario(username, password, phoneNumber,50);
                    openMainMenu();
                    // Fecha a janela de registro
                    dispose();
                } else {
                    // Se a validação falhar, limpa os campos e notifica o usuário
                    JOptionPane.showMessageDialog(SignMenu.this, "senhas nao identicas!");
                    usernameField.setText("");
                    passwordField.setText("");
                    confirmPasswordField.setText("");
                    phoneNumberField.setText("");
                }

            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Aqui você pode definir a ação para o botão Cancelar, por exemplo, fechar a janela de registro
                dispose(); // Isso fecha a janela de registro
                LoginMenu LoginMenu = new LoginMenu();
                LoginMenu.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SignMenu());
    }

    private boolean isValidLogin(String username, String password, String phoneNumber, String confirmPassword) {

        if (!username.isEmpty() && !password.isEmpty() && !phoneNumber.isEmpty() && password.equals(confirmPassword)) {
            return true;
        } else {
            return false;
        }
    }


    private void openMainMenu() {
        // Aqui você pode abrir o menu principal da sua aplicação
        GamePanel gamePanel = new GamePanel();
        GameWindow gameWindow = new GameWindow(gamePanel); // Supondo que GameWindow seja a janela principal do jogo
    }

    private void salvarUsuarioEmXML(Usuario usuario) {

    }







    public static void depositAmount(String phoneNumber, double amount) {
        try {
            File file = new File("usuarios.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList nodeList = doc.getElementsByTagName("usuario");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element usuarioElement = (Element) nodeList.item(i);
                String userPhoneNumber = usuarioElement.getElementsByTagName("telefone").item(0).getTextContent();
                if (userPhoneNumber.equals(phoneNumber)) {
                    double currentBalance = Double.parseDouble(usuarioElement.getElementsByTagName("saldo").item(0).getTextContent());
                    double newBalance = currentBalance + amount;
                    usuarioElement.getElementsByTagName("saldo").item(0).setTextContent(String.valueOf(newBalance));

                    // Salvar as alterações de volta no arquivo XML
                    TransformerFactory transformerFactory = TransformerFactory.newInstance();
                    Transformer transformer = transformerFactory.newTransformer();
                    transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                    DOMSource source = new DOMSource(doc);
                    StreamResult result = new StreamResult(file);
                    transformer.transform(source, result);

                    JOptionPane.showMessageDialog(null, "Depósito bem-sucedido! Novo saldo: " + newBalance);
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Usuário não encontrado com o número de telefone especificado.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao depositar.");
        }
    }




}
