import Inputs.KeyboardInputs;
import Inputs.MouseInputs;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

public class GamePanel extends JPanel {
    private MouseInputs mouseinputs;
    private BufferedImage backgroundImage;
    private JButton betButton;
    private JButton withdrawButton; // Novo botão para a retirada
    private JTextField betAmountField;
    private JLabel multiplierLabel;
    private int userBalance = (int) Usuario.getSaldo();
    private int betAmount;
    private int multiplier = 1;
    private boolean betPlaced = false;

    public GamePanel() {
        mouseinputs = new MouseInputs();
        addKeyListener(new KeyboardInputs());
        addMouseListener(mouseinputs);

        // Carregar imagem de fundo
        try {
            backgroundImage = ImageIO.read(new File("C:\\Users\\user\\Desktop\\MOP\\TP3\\AVIATOR-PROJECT\\AVIATOR_PROJECT\\src\\res\\BackGround.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Configurar botão para a aposta
        betButton = new JButton("Aposta");
        betButton.setBackground(Color.green);

        betButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!betPlaced) {
                    String betAmountText = betAmountField.getText();
                    if (!betAmountText.isEmpty()) {
                        betAmount = Integer.parseInt(betAmountText);
                        betPlaced = true;
                        betButton.setEnabled(false);
                        withdrawButton.setEnabled(true); // Desabilitar o botão de retirada após a aposta
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    for (int i = 5; i >= 0; i--) {
                                        Thread.sleep(1000);
                                        if (i == 0) {
                                            determineResult();
                                        }
                                    }
                                } catch (InterruptedException ex) {
                                    ex.printStackTrace();
                                }
                            }
                        }).start();
                    }
                }
            }
        });

        // Configurar botão para a retirada
        withdrawButton = new JButton("Retirada");
        withdrawButton.setBackground(Color.red);
        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!betPlaced) {
                    JOptionPane.showMessageDialog(GamePanel.this, "Você retirou sua aposta.");
                    betAmountField.setText("");
                }
            }
        });

        // Configurar campo de entrada de texto para a quantidade de aposta
        betAmountField = new JTextField();
        betAmountField.setPreferredSize(new Dimension(100, 25));

        // Configurar rótulo para o multiplicador
        multiplierLabel = new JLabel("Multiplicador: " + multiplier);

        // Adicionar componentes ao painel
        setLayout(new BorderLayout());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(betAmountField);
        bottomPanel.add(betButton);
        bottomPanel.add(withdrawButton); // Adicionar o botão de retirada
        add(bottomPanel, BorderLayout.SOUTH);
        add(multiplierLabel, BorderLayout.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Desenhar imagem de fundo
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Desenhar texto "aviator"
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        FontMetrics metrics = g.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth("Aviator")) / 2;
        int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
        g.drawString("Aviator", x, y);

        // Desenhar saldo do usuário no canto superior direito
        g.drawString("Saldo: $" + userBalance, getWidth() - 150, 50);
    }

    private void determineResult() {
        Random rand = new Random();
        int maxMultiplier = rand.nextInt(10) + 1; // Valor aleatório entre 1 e 10
        if (multiplier < maxMultiplier) {
            multiplierLabel.setText("Multiplicador: " + maxMultiplier);
            int winnings = betAmount * multiplier;
            userBalance += winnings;
            JOptionPane.showMessageDialog(GamePanel.this, "Parabéns! Você ganhou $" + winnings + "!");
        } else {
            JOptionPane.showMessageDialog(GamePanel.this, "Você perdeu! O multiplicador atingiu seu limite.");
        }
        betPlaced = false;
        betButton.setEnabled(true);
        withdrawButton.setEnabled(true); // Habilitar o botão de retirada após o resultado
        multiplier = 1;
        multiplierLabel.setText("Multiplicador: " + multiplier);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 600);
    }
}


