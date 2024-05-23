/**
 * Author - Belarmino Sacate
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// WithdrawWindow class similar to DepositWindow
public class WithdrawWindow extends JFrame implements AccountOperations {
    private JTextField phoneNumberField;
    private JTextField amountField;
    private GamePanel gamePanel;

    public WithdrawWindow(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
        setTitle("Withdraw Menu");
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
        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.setBackground(Color.gray);
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(Color.gray);

        panel.add(withdrawButton);
        panel.add(cancelButton);

        add(panel);
        setVisible(true);

        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String phoneNumber = phoneNumberField.getText();
                double amount;

                try {
                    amount = Double.parseDouble(amountField.getText());

                    int newBalance = SignMenu.depositAmount(phoneNumber, (-1)*amount);
                    gamePanel.updateUserBalance(newBalance);
                    dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(WithdrawWindow.this, "Por favor, insira um valor válido.");
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> new WithdrawWindow(null));
//    }
}