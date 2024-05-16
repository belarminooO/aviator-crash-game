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

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;


public class GamePanel extends JPanel {
    private BufferedImage backgroundImage;
    private JButton betButton;
    private JButton withdrawButton;
    private boolean withdrawButtonPressed;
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
                        if (betAmount <= userBalance) {
                            betPlaced = true;
                            betButton.setEnabled(false);
                            withdrawButton.setEnabled(true); // Habilitar o botão de retirada após a aposta
                            withdrawButtonPressed = false;
                            startMultiplierTimer();
                        } else {
                            JOptionPane.showMessageDialog(GamePanel.this, "Saldo insuficiente.");
                        }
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
                if (betPlaced) {
                    withdrawButtonPressed = true;
                    determineResult();
                }
            }
        });

        JButton depositButton = new JButton("Deposito");
        depositButton.setBackground(Color.gray);
        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DepositWindow depositWindow = new DepositWindow(GamePanel.this);
                depositWindow.setVisible(true);
            }
        });

        // Configurar campo de entrada de texto para a quantidade de aposta
        betAmountField = new JTextField();
        betAmountField.setPreferredSize(new Dimension(100, 25));

        // Configurar rótulo para o multiplicador
        multiplierLabel = new JLabel("" + multiplier);
        multiplierLabel.setFont(new Font("Arial", Font.BOLD, 64)); // Tamanho aumentado para 64
        multiplierLabel.setHorizontalAlignment(JLabel.CENTER);
        multiplierLabel.setVerticalAlignment(JLabel.CENTER);
        multiplierLabel.setForeground(Color.green); // Cor alterada para verde

        // Adicionar componentes ao painel
        setLayout(new BorderLayout());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        // Adição dos 2 botões e do espaço de aposta ao bottomPanel
        bottomPanel.add(betAmountField);
        bottomPanel.add(betButton);
        bottomPanel.add(withdrawButton);
        bottomPanel.add(depositButton);

        add(bottomPanel, BorderLayout.SOUTH); // Adição do painel dos botões ao GamePanel
        add(multiplierLabel, BorderLayout.CENTER); // Adição do label do texto ao GamePanel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Verifica se a imagem foi carregada, e depois pinta com as dimensões da janela - GamePanel
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Desenhar saldo do usuário no canto superior direito
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Saldo: $" + userBalance, getWidth() - 150, 50);
    }

    private void startMultiplierTimer() {
        Random rand = new Random();
        float maxMultiplier = 1.0f + rand.nextFloat() * 9.0f; // Valor aleatório entre 1.0 e 10.0

        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            float i = 0;

            @Override
            public void run() {

                if (!withdrawButtonPressed) {
                    multiplier += 0.1f;
                    multiplier = Math.round(multiplier * 10.0f) / 10.0f;
                    multiplierLabel.setText("" + multiplier);

                    if (multiplier >= maxMultiplier) {
                        multiplierLabel.setBackground(Color.red);
                        stopMultiplierTimer();
                        userBalance -= betAmount;
                        playSound("C:\\Users\\user\\Desktop\\MOP\\TP3\\AVIATOR-PROJECT\\AVIATOR_PROJECT\\src\\Audio\\vootwo.wav");
                        resetGame();

                    }
                }
            }
        }, 0, 500); // Aumentar o multiplicador a cada 500 milissegundos
    }

    public void updateUserBalance(int newBalance) {
        this.userBalance = newBalance;
        repaint();
    }

    private void stopMultiplierTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    private void determineResult() {
        stopMultiplierTimer();
        if (withdrawButtonPressed && betPlaced) {
            float winnings = betAmount * multiplier;
            userBalance += Math.round(winnings);
            resetGame();
        }
    }

    private void resetGame() {
        betPlaced = false;
        withdrawButton.setEnabled(false);
        multiplier = 1.0f;
        multiplierLabel.setText("" + multiplier);
        repaint();
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                betButton.setEnabled(true);
            }
        }, 2000); // 2000 milissegundos = 2 segundos

    }

    private void playSound(String soundFile) {
        try {
            File audioFile = new File(soundFile);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

}
