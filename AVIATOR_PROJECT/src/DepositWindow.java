/**
 * Author - Belarmino Sacate
 */


/**
 * importes para trabalhar com swing
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DepositWindow extends JFrame implements AccountOperations {

    /**
     * declaracao de variaveis
     */
    private JTextField phoneNumberField;
    private JTextField amountField;
    private GamePanel gamePanel;

    public DepositWindow(GamePanel gamePanel) {
        /**
         *criacao da janela de deposito
         */
        this.gamePanel = gamePanel;
        setTitle("Deposit Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(468, 555);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // Labels
        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        JLabel amountLabel = new JLabel("Amount:");

        // Text Fields
        phoneNumberField = new JTextField();
        amountField = new JTextField();

        panel.add(phoneNumberLabel);
        panel.add(phoneNumberField);
        panel.add(amountLabel);
        panel.add(amountField);

        // Buttons
        JButton depositButton = new JButton("Deposit");
        depositButton.setBackground(Color.gray);
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(Color.gray);

        panel.add(depositButton);
        panel.add(cancelButton);

        add(panel);
        setVisible(true);

        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String phoneNumber = phoneNumberField.getText();
                double amount;

                try {
                    amount = Double.parseDouble(amountField.getText());

                    int newBalance = SignMenu.depositAmount(phoneNumber, amount);
                    gamePanel.updateUserBalance(newBalance);
                    dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(DepositWindow.this, "Por favor, insira um valor válido.");
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Fecha a janela de depósito
            }
        });
    }

//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> new DepositWindow(null)); // Passa null por enquanto
//    }
}