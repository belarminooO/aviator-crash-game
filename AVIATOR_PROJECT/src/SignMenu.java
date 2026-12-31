/**
 * Author - Belarmino Sacate
 */

import javax.swing.*;

public class SignMenu extends JFrame {
    private final JTextField usernameField = new JTextField();
    private final JTextField phoneNumberField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JPasswordField confirmPasswordField = new JPasswordField();
    private final UsuarioXML usuarios;

    public SignMenu(UsuarioXML usuarios) {
        this.usuarios = usuarios;

        setTitle("Signin Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(468, 460);
        setLocationRelativeTo(null);

        JPanel panel = Estilo.formulario(this, "NOVA CONTA", 5);
        JButton registerButton = Estilo.botao("Register", Estilo.VERDE);
        JButton cancelButton = Estilo.botao("Cancel", Estilo.CINZENTO);

        panel.add(Estilo.rotulo("Name:"));
        panel.add(usernameField);
        panel.add(Estilo.rotulo("Phone Number:"));
        panel.add(phoneNumberField);
        panel.add(Estilo.rotulo("Password:"));
        panel.add(passwordField);
        panel.add(Estilo.rotulo("Confirm Password:"));
        panel.add(confirmPasswordField);
        panel.add(registerButton);
        panel.add(cancelButton);

        getRootPane().setDefaultButton(registerButton);

        registerButton.addActionListener(e -> registar());
        cancelButton.addActionListener(e -> {
            dispose();
            new LoginMenu(usuarios).setVisible(true);
        });
    }

    private void registar() {
        String username = usernameField.getText();
        String phoneNumber = phoneNumberField.getText();
        String password = new String(passwordField.getPassword());

        if (!password.equals(new String(confirmPasswordField.getPassword()))) {
            JOptionPane.showMessageDialog(this, "As senhas não coincidem.");
            return;
        }

        try {
            usuarios.registar(username, password, phoneNumber);
            new GameWindow(new GamePanel(usuarios.login(username, password, phoneNumber), usuarios));
            dispose();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage()); // Os campos ficam preenchidos para corrigir
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao salvar usuário em XML.");
        }
    }
}
