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
import java.util.Timer;
import java.util.TimerTask;

public class GamePanel extends JPanel {
    private BufferedImage backgroundImage;
    private JButton betButton;
    private JButton withdrawButton;
    private JTextField betAmountField;
    private JLabel multiplierLabel;
    private int userBalance = (int) Usuario.getSaldo();
    private int betAmount;
    private float multiplier = 1.0f;
    private boolean betPlaced = false;
    private Timer timer;

    public GamePanel() {
        addMouseListener(new MouseInputs());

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
                        startMultiplierTimer();
                    }
                }
            }
        });

        // Configurar botão para a retirada
        withdrawButton = new JButton("Retirada");
        withdrawButton.setBackground(Color.red);
        withdrawButton.setEnabled(false);
        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!betPlaced) {
                    JOptionPane.showMessageDialog(GamePanel.this, "Você retirou sua aposta.");
                    betAmountField.setText("");
                } else {
                    stopMultiplierTimer();
                    determineResult();
                }
            }
        });

        // Configurar campo de entrada de texto para a quantidade de aposta
        betAmountField = new JTextField();
        betAmountField.setPreferredSize(new Dimension(100, 25));

        // Configurar rótulo para o multiplicador
        multiplierLabel = new JLabel("Multiplicador: " + multiplier);
        multiplierLabel.setFont(new Font("Arial", Font.BOLD, 32)); // Tamanho aumentado para 32
        multiplierLabel.setHorizontalAlignment(JLabel.CENTER);
        multiplierLabel.setVerticalAlignment(JLabel.CENTER);
        multiplierLabel.setForeground(Color.green); // Cor alterada para branco

        // Adicionar componentes ao painel
        setLayout(new BorderLayout());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(betAmountField);
        bottomPanel.add(betButton);
        bottomPanel.add(withdrawButton);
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
//        g.drawString("Aviator", x, y);

        // Desenhar saldo do usuário no canto superior direito
        g.drawString("Saldo: $" + userBalance, getWidth() - 150, 50);
    }

    private void startMultiplierTimer() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (multiplier < 10.0f) {
                    multiplier += 0.1f;
                    multiplier = Math.round(multiplier * 10.0f) / 10.0f;
                    multiplierLabel.setText("Multiplicador: " + multiplier);
                } else {
                    stopMultiplierTimer();
                    determineResult();
                }
            }
        }, 0, 1000); // Aumentar o multiplicador a cada segundo
    }

    private void stopMultiplierTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    private void determineResult() {
        Random rand = new Random();
        float maxMultiplier = rand.nextFloat() * 10.0f; // Valor aleatório entre 0 e 10
        if (multiplier < maxMultiplier) {
            float winnings = betAmount * multiplier;
            userBalance += Math.round(winnings);
            JOptionPane.showMessageDialog(GamePanel.this, "Parabéns! Você ganhou $" + Math.round(winnings) + "!");
        } else {
            JOptionPane.showMessageDialog(GamePanel.this, "Você perdeu! O multiplicador atingiu seu limite.");
        }
        betPlaced = false;
        betButton.setEnabled(true);
        withdrawButton.setEnabled(false);
        multiplier = 1.0f;
        multiplierLabel.setText("Multiplicador: " + multiplier);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 600);
    }
}
