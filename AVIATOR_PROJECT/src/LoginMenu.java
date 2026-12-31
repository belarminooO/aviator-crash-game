/**
 * Author - Belarmino Sacate
 */

import javax.swing.*;

public class LoginMenu extends JFrame {

    /**
     * Declaracao das variaveis
     */
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JTextField phoneNumberField = new JTextField();
    private final UsuarioXML usuarios;

    public LoginMenu(UsuarioXML usuarios) {
        this.usuarios = usuarios;

        setTitle("Login Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(468, 400);
        setLocationRelativeTo(null);

        JPanel panel = Estilo.formulario(this, "AVIATOR", 4);
        JButton loginButton = Estilo.botao("Login", Estilo.VERDE);
        JButton signinButton = Estilo.botao("Sign In", Estilo.CINZENTO);

        panel.add(Estilo.rotulo("Name:"));
        panel.add(usernameField);
        panel.add(Estilo.rotulo("Phone Number:"));
        panel.add(phoneNumberField);
        panel.add(Estilo.rotulo("Password:"));
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(signinButton);

        getRootPane().setDefaultButton(loginButton); // Enter faz login

        loginButton.addActionListener(e -> login());
        signinButton.addActionListener(e -> {
            dispose(); // Fecha a janela de login
            new SignMenu(usuarios).setVisible(true);
        });
    }

    private void login() {
        try {
            Usuario usuario = usuarios.login(usernameField.getText(),
                    new String(passwordField.getPassword()), phoneNumberField.getText());

            if (usuario == null) {
                JOptionPane.showMessageDialog(this, "Dados errados ou conta não existente.");
                passwordField.setText("");
                return;
            }

            new GameWindow(new GamePanel(usuario, usuarios));
            dispose();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao verificar login.");
        }
    }
}
