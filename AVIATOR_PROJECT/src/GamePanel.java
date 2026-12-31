/**
 * Author - Belarmino Sacate
 */

import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import java.util.Random;

public class GamePanel extends JPanel {
    private static final int INTERVALO = 500; // milissegundos entre cada subida do multiplicador
    private static final int MAX_HISTORICO = 8;

    private final Usuario usuario;
    private final UsuarioXML usuarios;
    private final Random random = new Random();
    private final Deque<Float> historico = new ArrayDeque<>();
    private final Timer timer = new Timer(INTERVALO, e -> subirMultiplicador());

    private BufferedImage backgroundImage;
    private Ronda ronda;

    private final JButton betButton = Estilo.botao("Aposta", Estilo.VERDE);
    private final JButton withdrawButton = Estilo.botao("Retirada", Estilo.VERMELHO);
    private final JTextField betAmountField = new JTextField("10");
    private final JLabel multiplierLabel = new JLabel("1.0x", JLabel.CENTER);
    private final JLabel statusLabel = new JLabel("Faça a sua aposta", JLabel.CENTER);

    public GamePanel(Usuario usuario, UsuarioXML usuarios) {
        this.usuario = usuario;
        this.usuarios = usuarios;

        /**
         * Carregamento da imagem de fundo, a partir da pasta src/res
         */
        try {
            backgroundImage = ImageIO.read(recurso("res/BackGround.jpg"));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Imagem de fundo não encontrada."); // O jogo funciona sem a imagem
        }

        JButton depositButton = Estilo.botao("Depósito", Estilo.CINZENTO);
        JButton saqueButton = Estilo.botao("Saque", Estilo.CINZENTO);

        betButton.addActionListener(e -> apostar());
        withdrawButton.addActionListener(e -> retirar());
        withdrawButton.setEnabled(false);
        depositButton.addActionListener(e -> new DepositWindow(this).setVisible(true));
        saqueButton.addActionListener(e -> new WithdrawWindow(this).setVisible(true));

        betAmountField.setPreferredSize(new Dimension(100, 38));
        betAmountField.setHorizontalAlignment(JTextField.CENTER);
        betAmountField.addActionListener(e -> apostar());

        multiplierLabel.setFont(new Font("Arial", Font.BOLD, 96));
        multiplierLabel.setForeground(Color.GREEN);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 22));
        statusLabel.setForeground(Color.WHITE);

        /**
         * Adicionacao dos componentes ao painel
         */
        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setOpaque(false);
        multiplierLabel.setVerticalAlignment(JLabel.BOTTOM);
        statusLabel.setVerticalAlignment(JLabel.TOP);
        centerPanel.add(multiplierLabel);
        centerPanel.add(statusLabel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 14));
        bottomPanel.setBackground(Estilo.FUNDO);
        bottomPanel.add(betAmountField);
        bottomPanel.add(betButton);
        bottomPanel.add(withdrawButton);
        bottomPanel.add(depositButton);
        bottomPanel.add(saqueButton);

        setBackground(Estilo.FUNDO);
        setLayout(new BorderLayout());
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        /**
         * Fundo escuro atras do multiplicador, para o texto se ler em cima do aviao
         */
        int centro = multiplierLabel.getParent().getHeight() / 2;
        g.setColor(new Color(10, 12, 20, 170));
        g.fillRoundRect(getWidth() / 2 - 230, centro - 115, 460, 165, 30, 30);

        /**
         * Desenhar o saldo no canto superior direito, alinhado pela largura do texto
         */
        String saldo = String.format(Locale.US, "Saldo: $%.2f", usuario.getSaldo());
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString(saldo, getWidth() - g.getFontMetrics().stringWidth(saldo) - 25, 45);

        /**
         * Desenhar os multiplicadores das ultimas rondas
         */
        g.setFont(new Font("Arial", Font.BOLD, 16));
        int x = 25;
        for (float valor : historico) {
            g.setColor(valor < 2 ? new Color(255, 130, 130) : new Color(130, 230, 150));
            g.drawString(valor + "x", x, 42);
            x += 60;
        }
    }

    /**
     * metodo para iniciar uma ronda
     */
    private void apostar() {
        if (ronda != null) {
            return;
        }

        try {
            double aposta = Double.parseDouble(betAmountField.getText().trim().replace(',', '.'));
            ronda = new Ronda(usuario, aposta, random);
        } catch (NumberFormatException e) {
            mostrar("Insira um valor válido", Color.ORANGE);
            return;
        } catch (IllegalArgumentException e) {
            mostrar(e.getMessage(), Color.ORANGE);
            return;
        }

        guardarSaldo();
        betButton.setEnabled(false);
        withdrawButton.setEnabled(true);
        multiplierLabel.setForeground(Color.GREEN);
        mostrar("O avião está a subir...", Color.WHITE);
        timer.start();
    }

    /**
     * metodo chamado pelo timer enquanto o aviao sobe
     */
    private void subirMultiplicador() {
        boolean continua = ronda.subir();
        multiplierLabel.setText(ronda.getMultiplicador() + "x");

        if (!continua) {
            multiplierLabel.setForeground(Color.RED);
            playSound("Audio/vootwo.wav");
            terminar("O avião fugiu! Perdeu a aposta.", new Color(255, 130, 130));
        }
    }

    /**
     * metodo para retirar os ganhos a meio da ronda
     */
    private void retirar() {
        if (ronda != null) {
            double ganhos = ronda.retirar();
            guardarSaldo();
            terminar(String.format(Locale.US, "Ganhou $%.2f!", ganhos), new Color(130, 230, 150));
        }
    }

    /**
     * metodo para preparar a proxima ronda
     */
    private void terminar(String mensagem, Color cor) {
        timer.stop();
        historico.addFirst(ronda.getMultiplicador());
        if (historico.size() > MAX_HISTORICO) {
            historico.removeLast();
        }
        ronda = null;
        withdrawButton.setEnabled(false);
        betButton.setEnabled(true);
        mostrar(mensagem, cor);
    }

    public void depositar(double valor) {
        usuario.depositar(valor);
        guardarSaldo();
        mostrar("Depósito efetuado", Color.WHITE);
    }

    public void levantar(double valor) {
        usuario.levantar(valor);
        guardarSaldo();
        mostrar("Saque efetuado", Color.WHITE);
    }

    private void mostrar(String mensagem, Color cor) {
        statusLabel.setText(mensagem);
        statusLabel.setForeground(cor);
        repaint();
    }

    private void guardarSaldo() {
        try {
            usuarios.guardarSaldo(usuario);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao atualizar saldo no XML.");
        }
    }

    /**
     * Os ficheiros sao procurados junto das classes, para funcionar em qualquer computador
     */
    private static URL recurso(String nome) {
        return GamePanel.class.getResource(nome);
    }

    private void playSound(String soundFile) {
        try {
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(recurso(soundFile)));
            clip.start();
        } catch (Exception e) {
            System.err.println("Não foi possível tocar o som."); // O jogo continua sem som
        }
    }
}
