import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DepositWindow extends JFrame {

    private JTextField phoneNumberField;
    private JTextField amountField;

    public DepositWindow() {
        setTitle("Deposit Window");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneNumberField = new JTextField();
        JLabel amountLabel = new JLabel("Amount:");
        amountField = new JTextField();

        JButton depositButton = new JButton("Deposit");
        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deposit();
            }
        });

        panel.add(phoneLabel);
        panel.add(phoneNumberField);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(new JLabel()); // Empty label for layout
        panel.add(depositButton);

        add(panel);
        setVisible(true);
    }

    private void deposit() {
        String phoneNumber = phoneNumberField.getText();
        double amount;
        try {
            amount = Double.parseDouble(amountField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount");
            return;
        }

        // Aqui você pode chamar o método em SignMenu para fazer o depósito no usuário especificado
//        SignMenu.depositAmount(phoneNumber, amount);
        dispose();
    }
}
