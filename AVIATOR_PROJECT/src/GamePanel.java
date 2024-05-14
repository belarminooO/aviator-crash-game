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
                        withdrawButton.setEnabled(true); // abilitar o botão de retirada após a aposta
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
                    // se o botao for precionado e n tiver nenhuma aposta
//                    JOptionPane.showMessageDialog(GamePanel.this, "Você retirou sua aposta.");
                    betAmountField.setText("");
                } else {
                    // se o botao for precionador e tiver uma posta
                    stopMultiplierTimer();  // para o multiplicador
                    determineResult(); // para saber se o utilizador ganhou ou perdeu ao clicar em retirada
                }
            }
        });

        JButton DepositButton = new JButton("Deposito");
        DepositButton.setBackground(Color.gray);


        DepositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DepositWindow depositWindow = new DepositWindow();
                depositWindow.setVisible(true);
            }
        });


        // Configurar campo de entrada de texto para a quantidade de aposta
        betAmountField = new JTextField();
        betAmountField.setPreferredSize(new Dimension(100, 25));

        // Configurar rótulo para o multiplicador
        multiplierLabel = new JLabel("" + multiplier);
        multiplierLabel.setFont(new Font("Arial", Font.BOLD, 64)); // Tamanho aumentado para 32
        multiplierLabel.setHorizontalAlignment(JLabel.CENTER);
        multiplierLabel.setVerticalAlignment(JLabel.CENTER);
        multiplierLabel.setForeground(Color.green); // Cor alterada para branco

        // Adicionar componentes ao painel
        setLayout(new BorderLayout());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));


        // adicao dos 2 botoes e do espaco de aposta ao bottomPanel
        bottomPanel.add(betAmountField);
        bottomPanel.add(betButton);
        bottomPanel.add(withdrawButton);
        bottomPanel.add(DepositButton);

        add(bottomPanel, BorderLayout.SOUTH); // adicao do painel dos botoes ao do ao Gamepanel
        add(multiplierLabel, BorderLayout.CENTER);// adicao do label do texto ao GamePanel
    }




    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // verrifica se a imagem foi carregada, e depois pinta com as dimencoes da janela - GamePanel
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
            //usado para agendar a tarefa com um intervalo de tempo fixo entre as execuções. No caso, a tarefa será executada a cada 500 milissegundos
            @Override
            //método run() da classe TimerTask, que será executado sempre que a tarefa for agendada para ser executada.
            public void run() {
                if (multiplier < 10.0f) {
                    multiplier += 0.1f;
                    multiplier = Math.round(multiplier * 10.0f) / 10.0f;
                    multiplierLabel.setText("" + multiplier);
                } else {
                    stopMultiplierTimer();
                    determineResult();
                    userBalance -= betAmount;
                }
            }
        }, 0, 500); // Aumentar o multiplicador a cada segundo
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
            //JOptionPane.showMessageDialog(GamePanel.this, "Parabéns! Você ganhou $" + Math.round(winnings) + "!");
        } else {

            userBalance -= betAmount;
            //JOptionPane.showMessageDialog(GamePanel.this, "Você perdeu! O multiplicador atingiu seu limite.");
        }
        betPlaced = false;
        betButton.setEnabled(true);
        withdrawButton.setEnabled(false);
        multiplier = 1.0f;
        multiplierLabel.setText("" + multiplier);
    }

}
