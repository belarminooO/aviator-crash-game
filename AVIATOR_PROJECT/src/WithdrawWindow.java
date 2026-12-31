/**
 * Author - Belarmino Sacate
 */

import javax.swing.*;

public class WithdrawWindow extends JFrame {

    public WithdrawWindow(GamePanel gamePanel) {
        setTitle("Withdraw Menu");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha so esta janela, o jogo continua
        setSize(420, 260);
        setLocationRelativeTo(gamePanel);

        JPanel panel = Estilo.formulario(this, "SAQUE", 2);
        JTextField amountField = new JTextField();
        JButton confirmButton = Estilo.botao("Withdraw", Estilo.VERMELHO);
        JButton cancelButton = Estilo.botao("Cancel", Estilo.CINZENTO);

        panel.add(Estilo.rotulo("Amount:"));
        panel.add(amountField);
        panel.add(confirmButton);
        panel.add(cancelButton);

        getRootPane().setDefaultButton(confirmButton);

        confirmButton.addActionListener(e -> {
            try {
                gamePanel.levantar(Double.parseDouble(amountField.getText().trim().replace(',', '.')));
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, insira um valor válido.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        cancelButton.addActionListener(e -> dispose());
    }
}
